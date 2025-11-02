package com.bcpraha.prj.sdsc.bl.facade.to.participation;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiTocDealerAgreementOTO}
 * </p>
 * <p>
 * Description: TOC Dealer agreement OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.06.2024 19:21
 */
@PlTO
public interface BCiTocDealerAgreementOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return identifier of the agreement
	 */
	@NotNull
	BCcDataId getAgreementId();

	/**
	 * Gets dealer number which is associated with the salesman
	 *
	 * @return dealer number
	 */
	String getDealerNumber();

	/**
	 * Gets dealer name which is associated with the salesman
	 *
	 * @return dealer name
	 */
	String getDealerName();

	/**
	 * Indicates whether dealer has accepted the last agreement
	 *
	 * @return <code>true</code> if the user has accepted the last agreement; otherwise <code>false</code>
	 */
	boolean isTocAccepted();

	/**
	 * Gets the last agreement acceptance date; Returns <code>null</code> if the salesman has not accepted the last agreement yet (-&gt; {@link #isTocAccepted()} == <code>false</code>)
	 *
	 * @return the last agreement acceptance date
	 */
	Date getTocAcceptanceDate();

	/**
	 * Accepted by username
	 *
	 * @return accepted by username
	 */
	String getTocAcceptedByUserName();

	/* Permissions */

	/**
	 * @return agreement acceptance permission level
	 */
	BCnPermissionLevel getDealerTocAcceptancePermissionLevel();

	/**
	 * @return agreement rejection permission level
	 */
	BCnPermissionLevel getDealerTocRejectionPermissionLevel();

}
