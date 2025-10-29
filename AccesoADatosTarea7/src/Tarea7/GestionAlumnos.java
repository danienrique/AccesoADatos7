package Tarea7;

import java.util.ArrayList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.Result;

import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Text;


public class GestionAlumnos {
	private ArrayList<Alumno> listaAlumnos = new ArrayList<>();
	GestionAlumnos(){
		
	}
	GestionAlumnos(ArrayList<Alumno> alum){
		this.listaAlumnos = alum;
	}
	public ArrayList<Alumno> getListaAlumnos() {
		return listaAlumnos;
	}
	public void setListaAlumnos(ArrayList<Alumno> listaAlumnos) {
		this.listaAlumnos = listaAlumnos;
	}
	
	public void meterEnXML() {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		try {
			DocumentBuilder builder = factory.newDocumentBuilder();
			DOMImplementation implementation = builder.getDOMImplementation();
			Document document = implementation.createDocument(null, "Alumnos", null);
			document.setXmlVersion("1.0");
			for(int i = 0; i<listaAlumnos.size();i++) {
				Element alumno = document.createElement("alumno");
				document.getDocumentElement().appendChild(alumno);
				crearElementoAlumno("nia", Integer.toString(listaAlumnos.get(i).getNia()), alumno, document);
				crearElementoAlumno("Nombre", listaAlumnos.get(i).getNombre(), alumno, document);
				crearElementoAlumno("Apellidos", listaAlumnos.get(i).getApellidos(), alumno, document);
				crearElementoAlumno("Ciclo", listaAlumnos.get(i).getCiclo(), alumno, document);
				crearElementoAlumno("Curso", listaAlumnos.get(i).getCurso(), alumno, document);
				crearElementoAlumno("Grupo", listaAlumnos.get(i).getGrupo(), alumno, document);
				crearElementoAlumno("Genero", Character.toString(listaAlumnos.get(i).getGenero()), alumno, document);
				crearElementoAlumno("FechaNacimiento", listaAlumnos.get(i).getFecha_nacimiento().toString(), alumno, document);
			}
			Source source = new DOMSource(document);
			Result result = new StreamResult(new java.io.File("Alumnos.xml"));
			Transformer transformer = TransformerFactory.newInstance().newTransformer();
			transformer.transform(source, result);
		}catch(Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
	public void crearElementoAlumno(String dato, String contenido, Element alumno, Document documento) {
		Element elem = documento.createElement(dato);
		Text text = documento.createTextNode(contenido);
		elem.appendChild(text);
		alumno.appendChild(elem);
	}
	
}
