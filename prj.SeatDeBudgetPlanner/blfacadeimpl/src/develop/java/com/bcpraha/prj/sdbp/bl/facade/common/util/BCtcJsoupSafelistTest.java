package com.bcpraha.prj.sdbp.bl.facade.common.util;

import static org.testng.AssertJUnit.assertEquals;

import java.util.Arrays;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/**
 * <p>
 * Title: {@link BCtcJsoupSafelistTest}
 * </p>
 * <p>
 * Description: BCtcJsoupSafelist test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.hruska
 * @date 30.10.2023 8:47
 */
public class BCtcJsoupSafelistTest {

	private static final String[] BACKGROUND_COLOR_HTML_CODES = new String[]{"rgb(252, 193, 103)", "hsl(36, 96.1%, 69.6%)", "#fcc167"};

	private static BCcJsoupSafelist safelist;

	@BeforeClass
	public static void setup() {
		safelist = BCcJsoupSafelist.simpleText();
		safelist.addTags("div", "span", "ul", "ol", "li", "br");
		safelist.addAllowedAttributeValue("span", "style", "white-space:pre");
		Arrays.stream(BACKGROUND_COLOR_HTML_CODES)
				.forEach(c -> safelist.addAllowedAttributeValue(":all", "style", "background-color:" + c));
	}

	@AfterClass
	public static void tearDown() {
		safelist = null;
	}

	@Test
	public void cleanBasicHTML() {
		String htmlString = "<span style=\"white-space: pre;\">SEAT Ibiza:</span><div style=\"font-family: seatBcn-Medium, "
				+ "roboto-v20-latin-regular, proxima_nova_regular, arial, tahoma, helvetica, sans-serif; font-size: 13px;\"><ul><li>4%</li></ul>"
				+ "<div>SEAT Arona:</div></div><div style=\"font-family: seatBcn-Medium, roboto-v20-latin-regular, proxima_nova_regular, arial, "
				+ "tahoma, helvetica, sans-serif; font-size: 13px;\"><ul><li>4%</li></ul><div>SEAT Leon:</div><div><ul><li>2%</li><li>7% (PHEV)"
				+ "</li></ul><div>SEAT Leon Sportstourer</div></div><div><ul><li>1%</li><li>7% (PHEV)</li></ul></div><div><br></div></div><div "
				+ "style=\"font-family: seatBcn-Medium, roboto-v20-latin-regular, proxima_nova_regular, arial, tahoma, helvetica, sans-serif; "
				+ "font-size: 13px;\"><div>SEAT Ateca:</div></div><div style=\"font-family: seatBcn-Medium, roboto-v20-latin-regular, "
				+ "proxima_nova_regular, arial, tahoma, helvetica, sans-serif; font-size: 13px;\"><ul><li>3%</li></ul><div>SEAT Tarraco:</div>"
				+ "</div><div style=\"font-family: seatBcn-Medium, roboto-v20-latin-regular, proxima_nova_regular, arial, tahoma, helvetica, "
				+ "sans-serif; font-size: 13px;\"><ul><li>1%</li><li>3% (TDI)</li><li>7% (PHEV) Kaufvertragsdatum ab 08.08.2023</li></ul><div>"
				+ "SEAT Alhambra:</div></div><div style=\"\"><ul style=\"font-family: seatBcn-Medium, roboto-v20-latin-regular, "
				+ "proxima_nova_regular, arial, tahoma, helvetica, sans-serif; font-size: 13px;\"><li>5%</li></ul><div style=\"\">"
				+ "<span style=\"white-space: pre; font-size: 13.3333px;\">Die Prämienhöhe bezieht sich auf die UPE netto.</span></div></div>";

		String expectedCleanedHtmlString = "<span style=\"white-space: pre;\">SEAT Ibiza:</span><div><ul><li>4%</li></ul><div>SEAT Arona:</div></div>"
				+ "<div><ul><li>4%</li></ul><div>SEAT Leon:</div><div><ul><li>2%</li><li>7% (PHEV)</li></ul><div>SEAT Leon Sportstourer</div></div>"
				+ "<div><ul><li>1%</li><li>7% (PHEV)</li></ul></div><div><br></div></div><div><div>SEAT Ateca:</div></div><div><ul><li>3%</li></ul>"
				+ "<div>SEAT Tarraco:</div></div><div><ul><li>1%</li><li>3% (TDI)</li><li>7% (PHEV) Kaufvertragsdatum ab 08.08.2023</li></ul><div>"
				+ "SEAT Alhambra:</div></div><div><ul><li>5%</li></ul><div><span>Die Prämienhöhe bezieht sich auf die UPE netto.</span></div></div>";

		String cleanedHtmlString = Jsoup.clean(htmlString, "", safelist, new Document.OutputSettings().prettyPrint(false));
		assertEquals(expectedCleanedHtmlString, cleanedHtmlString);
	}

	@Test
	public void keepDefinedBackgroundHTMLColor() {
		String htmlString = "<b style=\"background-color: rgb(252, 193, 103);\">This</b>"
				+ "<i style=\"background-color: rgb(252, 193, 103);\">is</i>"
				+ "<u style=\"background-color: #fcc167\">some</u>"
				+ "<span style=\"background-color: lime;\">colored</span>"
				+ "<span style=\"white-space: pre; background-color: hsl(36, 96.1%, 69.6%);\">test</span>"
				+ "<div>"
				+ "<ol>"
				+ "<li style=\"background-color: rgb(252, 193, 103);\"><span>string</span></li>"
				+ "<li><span style=\"background-color: rgb(252, 193, 103);\">to</span></li>"
				+ "</ol>"
				+ "<ul style=\"background-color: rgb(252, 193, 103);\">"
				+ "<li>show</li>"
				+ "<li>the</li>"
				+ "</ul>"
				+ "</div>"
				+ "<div style=\"background-color: rgb(252, 193, 103);\">HTML cleaner functionality</div>";

		String expectedCleanedHtmlString = "<b style=\"background-color: rgb(252, 193, 103);\">This</b>"
				+ "<i style=\"background-color: rgb(252, 193, 103);\">is</i>"
				+ "<u style=\"background-color: #fcc167\">some</u>"
				+ "<span>colored</span>"
				+ "<span style=\"white-space: pre; background-color: hsl(36, 96.1%, 69.6%);\">test</span>"
				+ "<div>"
				+ "<ol>"
				+ "<li style=\"background-color: rgb(252, 193, 103);\"><span>string</span></li>"
				+ "<li><span style=\"background-color: rgb(252, 193, 103);\">to</span></li>"
				+ "</ol>"
				+ "<ul style=\"background-color: rgb(252, 193, 103);\">"
				+ "<li>show</li>"
				+ "<li>the</li>"
				+ "</ul>"
				+ "</div>"
				+ "<div style=\"background-color: rgb(252, 193, 103);\">HTML cleaner functionality</div>";

		String cleanedHtmlString = Jsoup.clean(htmlString, "", safelist, new Document.OutputSettings().prettyPrint(false));
		assertEquals(expectedCleanedHtmlString, cleanedHtmlString);
	}

}
