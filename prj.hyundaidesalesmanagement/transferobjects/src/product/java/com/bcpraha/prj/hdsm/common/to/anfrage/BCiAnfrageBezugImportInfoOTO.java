package com.bcpraha.prj.hdsm.common.to.anfrage;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiAnfrageBezugImportInfoOTO}
 * </p>
 * <p>
 * Description: Result of Bezug-Import routine
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 21-09-2023 12:41
 */
@PlTO
public interface BCiAnfrageBezugImportInfoOTO extends BCiOutputDataObject {

	/**
	 * @return data from the parsed file
	 */
	List<BCiAnfrageBezugItemOTO> getBezugList();

	/**
	 * @return String to be presented in a separate dialog after running of import from CSV
	 */
	List<String> getInfoMessageList();

}
