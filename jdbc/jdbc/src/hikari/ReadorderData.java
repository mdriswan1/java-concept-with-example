package hikari;

import java.io.File;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class ReadorderData {
	public static void main(String[] args) {
		try {
			File xmlFile=new File("employee.xml");
			SchemaFactory schemaFactory=SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
			Schema schema=schemaFactory.newSchema(new File("employee.xsd"));
			
			
			
			DocumentBuilderFactory factory=DocumentBuilderFactory.newInstance();
			factory.setSchema(schema);
			
			DocumentBuilder builder=factory.newDocumentBuilder();
			
			Document document=builder.parse(xmlFile);
			document.getDocumentElement().normalize();
			Element employeesElement=document.getDocumentElement();
			System.out.println("root Element : "+employeesElement.getNodeName());
			for(int i=0;i<2;i++) {
			
			
			Element employeeElement=(Element) employeesElement.getElementsByTagName("employee").item(i);
			
			String name=employeeElement.getElementsByTagName("name").item(0).getTextContent();
			String department=employeeElement.getElementsByTagName("department").item(0).getTextContent();
			
			String age =employeeElement.getElementsByTagName("age").item(0).getTextContent();
			
			System.out.println("name" +name +"age "+age +"department "+department);
			}
			
			
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		} 
	}
}

//<xs:schema xmlns:xs="http://www.w3.org/2001/xmlschema">
//<xs:element name="employees">
//	<xs:complexType>
//		<xs:sequence>
//			<xs:element name="employee" maxOccurs="unbounded">
//				<xs:complexType>
//					<xs:sequence>
//						<xs:element name="name" type="xs:string" />
//						<xs:element name="age" type="xs:integer" />
//						<xs:element name="department" type="xs:string" />
//
//						<xs:element name="department">
//							<xs:simpleType>
//								<xs:restriction base="xs:string">
//									<xs:enumeration value="IT"/>
//									<xs:enumeration value="Sales"/>
//									<xs:enumeration value="HR"/>
//									
//
//								</xs:restriction>
//
//							</xs:simpleType>
//						</xs:element>
//
//					</xs:sequence>
//				</xs:complexType>
//			</xs:element>
//
//		</xs:sequence>
//	</xs:complexType>
//</xs:element>
//</xs:schema>
//
