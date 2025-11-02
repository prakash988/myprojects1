package com.bcpraha.prj.hdsm.common.to.haendler;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiJvzEinstufungHistorieOTO}
 * </p>
 * <p>
 * Description: JVZ einstufung historie parent OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/21/2019 3:45 PM
 */
@PlTO
public interface BCiJvzEinstufungHistorieOTO extends BCiOutputDataObject {

	/**
	 * @return serial number of modifications already stored in the change log for this dealer and this year
	 */
	Long getIdJvzEinstufung();

	/**
	 * @return value stored as „JVZ-Einstufung“ when modifying JVZ-Einstufung LW
	 */
	Integer getJvzEinstufungLw();

	/**
	 * @return value stored as „JVZ-Einstufung“ when modifying JVZ-Einstufung VFW
	 */
	Integer getJvzEinstufungVfw();

	/**
	 * @return value stored as „JVZ-Einstufung“ when modifying JVZ-Einstufung VB
	 */
	Integer getJvzEinstufungVb();

	/**
	 * @return user who saved the modification of „JVZ-Einstufung“
	 */
	String getErfasstDurch();

	/**
	 * @return date when the modification of „JVZ-Einstufung“ has been saved
	 */
	Date getErfasstAm();

	/**
	 * @return text that the user entered in the field Begründung before saving the modification of the field „JVZ.Einstufung"
	 */
	String getBegrundung();
}
