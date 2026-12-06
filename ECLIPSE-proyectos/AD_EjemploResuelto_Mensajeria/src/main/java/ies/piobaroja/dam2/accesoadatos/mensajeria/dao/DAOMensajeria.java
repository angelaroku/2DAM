package ies.piobaroja.dam2.accesoadatos.mensajeria.dao;

import ies.piobaroja.dam2.accesoadatos.mensajeria.modelo.Mensajeria;
import ies.piobaroja.dam2.accesoadatos.mensajeria.modelo.Mensajero;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Writer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.stream.JsonReader;

public class DAOMensajeria {
	
	private static DAOMensajeria instancia=null;
	
	private Mensajeria mensajeria;
	
	private DAOMensajeria() {
		mensajeria=new Mensajeria();
	}
	
	public static DAOMensajeria getInstancia() {
		if (instancia==null) {
			instancia=new DAOMensajeria();
		}
		return instancia;
	}
	
	public void altaMensajero(String nombre, double sueldo) {
		Mensajero m=new Mensajero(nombre,sueldo);
		mensajeria.altaMensajero(m);
	}
	
	public Mensajero consultaMensajero(int codigo) {
		return mensajeria.consultaMensajero(codigo);
	}
	
	public boolean exportarMensajerosXML(String fichero) {
		String ruta="ficheros/xml/"+fichero+".xml";
		File file=new File(ruta);
		try {
			JAXBContext contexto=JAXBContext.newInstance(Mensajeria.class);
			Marshaller marshaller=contexto.createMarshaller();
			marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
			marshaller.marshal(mensajeria,file);
			
		} catch (JAXBException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
		return true;
	}
	
	public boolean exportarMensajerosJSON(String fichero) {
		Gson gson=new GsonBuilder().setPrettyPrinting().create();
		try (Writer writer = new FileWriter("ficheros/json/"+fichero+".json")){
			gson.toJson(mensajeria,writer);
			writer.flush();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
		
		return true;
	}
	
	public boolean exportarMensajerosCSV(String fichero) {
		try(BufferedWriter bw=new BufferedWriter(
				new FileWriter(new File("ficheros/csv/"+fichero+".csv")))) {
			bw.write("nombre;sueldo;estado;envios;");
			bw.newLine();
			for (Mensajero m: mensajeria.getMensajeros()) {
				bw.write(m.getNombre()+";"+
						m.getSueldo()+";"+
						(m.isLibre()?1:0)+";"+
						m.getNumMaxEnvios()+";");
				bw.newLine();
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
		return true;
	}
	
	public boolean exportarMensajerosOBJ(String fichero) {
		try (ObjectOutputStream oos=new ObjectOutputStream(
				new FileOutputStream(new File("ficheros/obj/"+fichero+".obj")))) {
			oos.writeObject(mensajeria);
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
		
		return true;
	}
	
	// Importar
	public boolean importMensajerosJSON(String fichero) {
		Gson gson=new Gson();
		try(FileReader fr=new FileReader("ficheros/json/"+fichero+".json")) {
			JsonReader reader=new JsonReader(fr);
			mensajeria=gson.fromJson(reader,Mensajeria.class);
		
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
		return true;
	}

	public boolean importMensajerosXML(String fichero) {
		try {
			JAXBContext contexto=JAXBContext.newInstance(Mensajeria.class);
			Unmarshaller unmarshaller=contexto.createUnmarshaller();
			mensajeria=(Mensajeria)unmarshaller.unmarshal(new File("ficheros/xml/"+fichero+".xml"));
		} catch (JAXBException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
		
		return true;
	}


	public boolean importMensajerosOBJ(String fichero) {
		try(ObjectInputStream ois=new ObjectInputStream(
				new FileInputStream(new File("ficheros/obj/"+
						fichero+".obj")))) {
			mensajeria=(Mensajeria)ois.readObject();
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return true;
	}
	

}
