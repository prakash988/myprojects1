package com.bcpraha.prj.hdsm.common.to.planer.detail;

import java.util.Date;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiJvzEinstufungHistorieOTO;

/**
 * <p>
 * Title: {@link BCiPlanerJvzEinstufungHistorieOTO}
 * </p>
 * <p>
 * Description: Transfer object representing one JVZ-Einstufung history record
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Miroslav Valcicak
 * @date 2/14/19 9:59 AM
 */
@PlTO
public interface BCiPlanerJvzEinstufungHistorieOTO extends BCiJvzEinstufungHistorieOTO {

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
