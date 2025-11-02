package com.bcpraha.prj.psafs.bl.core.protocol.condition.parser;

import org.apache.poi.ss.usermodel.Workbook;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionParser}
 * </p>
 * <p>
 * Description: Protocol base condition parser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Jul 18, 2014 10:55:32 AM
 */
public interface BCiProtocolBaseConditionParser<S extends BCiCarModelKey> {

	/**
	 * @param aWorkbook workbook
	 * @return contract condition data
	 */
	BCiProtocolBaseConditionData<S> parse(Workbook aWorkbook);
}
