package com.bcpraha.prj.hdsm.common.to.anfrage;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
/**
 * <p>
 * Title: {@link BCiAnfrageBezugVfwCheckTO}
 * </p>
 * <p>
 * Description: AnfrageBezugVFWCheckTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 05-10-2023 12:50
 */
public interface BCiAnfrageBezugVfwCheckTO extends BCiOutputDataObject, BCiInputDataObject {

	/**
	 * Gets the Jahr
	 * @return  Jahr value
	 */
	Integer getJahr();

	/**
	 * Gets the ModellSet Name
	 * @return  ModellSetName
	 */
	String getModellSetName();
}
