package com.bcpraha.prj.psafs.bl.common;

/**
 * <p>
 * Title: {@link BCsSystemPropertyHelper}
 * </p>
 * <p>
 * Description: Supports common global properties.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev$
 * @date 4.1.2011 16:00:12
 */
public class BCsSystemPropertyHelper {

	/**
	 * Sets system properties for default XML builders.
	 */
	public static void setSystemProperties() {
		System.setProperty("javax.xml.parsers.DocumentBuilderFactory", "com.sun.org.apache.xerces.internal.jaxp.DocumentBuilderFactoryImpl");
		System.setProperty("javax.xml.transform.TransformerFactory", "com.sun.org.apache.xalan.internal.xsltc.trax.TransformerFactoryImpl");
		System.setProperty("javax.xml.parsers.SAXParserFactory", "com.sun.org.apache.xerces.internal.jaxp.SAXParserFactoryImpl");
		System.setProperty("mail.mime.encodeparameters", "false");
	}

	public static final ClassLoader CLASS_LOADER = BCsSystemPropertyHelper.class.getClassLoader();

}
