package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBenefitITO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestProtocolITO}
 * </p>
 * <p>
 * Description: Protocol request protocol ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.11.2022 10:56
 */
@PlTO
public interface BCiProtocolRequestProtocolITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return protocol request id
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * @return the valid since
	 */
	@Nullable(false)
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	@Nullable(false)
	Date getValidUntil();

	/**
	 * @return the list of promo codes
	 */
	@Nullable(false)
	List<BCcDataId> getPromoCodeIdList();

	/**
	 * @return the comment
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_COMMENT_NULLABLE)
	String getComment();

	/**
	 * @return the list of protocol benefits
	 */
	@Valid
	@Nullable(false)
	List<BCiProtocolBenefitITO> getProtocolBenefitList();

}
