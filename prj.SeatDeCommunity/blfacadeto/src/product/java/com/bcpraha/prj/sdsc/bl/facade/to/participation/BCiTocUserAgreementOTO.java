package com.bcpraha.prj.sdsc.bl.facade.to.participation;

import java.util.List;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiTocUserAgreementOTO}
 * </p>
 * <p>
 * Description: User agreement OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.01.2019 14:17
 */
@PlTO
public interface BCiTocUserAgreementOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets display name of the user
	 *
	 * @return display name of the user
	 */
	String getDisplayName();

	/**
	 * Gets sale competition email
	 *
	 * @return sale competition email
	 */
	@Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.SC_EMAIL_LENGTH)
	String getSaleCompetitionEmail();

	/**
	 * @return identifier of the agreement
	 */
	@NotNull
	BCcDataId getAgreementId();

	/**
	 * Indicates whether user has accepted the last agreement
	 *
	 * @return <code>true</code> if the user has accepted the last agreement; otherwise <code>false</code>
	 */
	boolean isTocAccepted();

	/**
	 * Gets SEAT salesman number; Returns <code>null</code> if the salesman number is not known
	 *
	 * @return SEAT salesman number
	 */
	String getSeatSalesmanNumber();

	/**
	 * Get salesman type. If salesman is not registered return <code>null</code>.
	 *
	 * @return salesman type or <code>null</code> if salesman is not registered
	 */
	BCnSalesmanType getSalesmanType();

	/* Available data */

	/**
	 * Get all types for salesmen
	 *
	 * @return list of types for salesmen
	 */
	List<BCnSalesmanType> getAvailableSalesmanTypeList();

	/* Field permission */

	/**
	 * @return saet salesman number field viewing permission level
	 */
	BCnPermissionLevel getSeatSalesmanNumberFieldViewingPermissionLevel();

	/**
	 * @return saet salesman type modification permission level
	 */
	BCnPermissionLevel getSalesmanTypeModificationPermissionLevel();

	/* Action permissions */

	/**
	 * @return salesman registration permission level
	 */
	BCnPermissionLevel getSalesmanRegistrationPermissionLevel();

	/**
	 * @return agreement rejection permission level
	 */
	BCnPermissionLevel getTocAcceptancePermissionLevel();

	/**
	 * @return agreement rejection permission level
	 */
	BCnPermissionLevel getTocRejectionPermissionLevel();

}
