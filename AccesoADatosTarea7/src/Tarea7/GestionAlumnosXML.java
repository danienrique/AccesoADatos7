
package Tarea7;

import java.util.ArrayList;
//
//import javax.xml.parsers.DocumentBuilder;
//import javax.xml.parsers.DocumentBuilderFactory;
//import javax.xml.transform.dom.DOMSource;
//import javax.xml.transform.stream.StreamResult;
//import javax.xml.transform.Source;
//import javax.xml.transform.Transformer;
//import javax.xml.transform.TransformerFactory;
//import javax.xml.transform.Result;
//
//import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class GestionAlumnosXML extends GestionAlumnos {

	public GestionAlumnosXML() {
		super();
	}

	public GestionAlumnosXML(ArrayList<Alumno> alum) {
		super(alum);
	}
	@Override
	public void crearElementoAlumno(String dato, String contenido, Element alumno, Document documento) {
		// TODO Auto-generated method stub
		alumno.setAttribute(dato, contenido);
		
	}
	
	
// Sobrescribimos el método para generar los alumnos como atributos
//	@Override
//	public void meterEnXML() {
//		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
//		try {
//			DocumentBuilder builder = factory.newDocumentBuilder();
//			DOMImplementation implementation = builder.getDOMImplementation();
//			Document document = implementation.createDocument(null, "Alumnos", null);
//			document.setXmlVersion("1.0");
//
//			for (Alumno a : getListaAlumnos()) {
//				Element alumno = document.createElement("alumno");
//
//				// Añadimos los datos como atributos
//				alumno.setAttribute("nia", Integer.toString(a.getNia()));
//				alumno.setAttribute("nombre", a.getNombre());
//				alumno.setAttribute("apellidos", a.getApellidos());
//				alumno.setAttribute("ciclo", a.getCiclo());
//				alumno.setAttribute("curso", a.getCurso());
//				alumno.setAttribute("grupo", a.getGrupo());
//				alumno.setAttribute("genero", Character.toString(a.getGenero()));
//				alumno.setAttribute("fecha_nacimiento", a.getFecha_nacimiento().toString());
//
//				document.getDocumentElement().appendChild(alumno);
//			}
//
//			Source source = new DOMSource(document);
//			Result result = new StreamResult(new java.io.File("Alumnos_Atributos.xml"));
//			Transformer transformer = TransformerFactory.newInstance().newTransformer();
//			transformer.transform(source, result);
//
//
//		} catch (Exception e) {
//			System.err.println("Error : " + e.getMessage());
//		}
//	}

}
