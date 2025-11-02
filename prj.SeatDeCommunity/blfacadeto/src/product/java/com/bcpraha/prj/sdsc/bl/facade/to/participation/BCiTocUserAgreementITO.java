package com.bcpraha.prj.sdsc.bl.facade.to.participation;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiTocUserAgreementITO}
 * </p>
 * <p>
 * Description: User agreement
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.01.2019 13:54
 */
@PlTO
public interface BCiTocUserAgreementITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return identifier of the agreement
	 */
	BCcDataId getAgreementId();

	/**
	 * Gets email
	 *
	 * @return email
	 */
	@NotNull
	@Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.SC_EMAIL_LENGTH)
	String getSaleCompetitionEmail();

	/**
	 * Indicates whether user has accepted the last agreement
	 *
	 * @return <code>true</code> if the user has accepted the last agreement; otherwise <code>false</code>
	 */
	boolean isTocAccepted();

}
