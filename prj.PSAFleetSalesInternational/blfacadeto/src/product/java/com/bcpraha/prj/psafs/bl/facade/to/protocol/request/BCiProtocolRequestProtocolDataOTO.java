package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBenefitOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolPromoCodeOTO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestProtocolDataOTO}
 * </p>
 * <p>
 * Description: Protocol request protocol data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.10.2022 15:38
 */
@PlTO
@BlTO
public interface BCiProtocolRequestProtocolDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return protocol request id
	 */
	@NotNull
	BCcDataId getProtocolRequestId();

	/* Current data */

	/**
	 * @return the valid since
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_PROTOCOL_VALID_SINCE_NULLABLE)
	Date getCurrentValidSince();

	/**
	 * @return the valid until
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CURRENT_PROTOCOL_VALID_UNTIL_NULLABLE)
	Date getCurrentValidUntil();

	/**
	 * @return the list of promo codes
	 */
	@Valid
	@Nullable(false)
	List<BCiProtocolPromoCodeOTO> getCurrentPromoCodeList();

	/**
	 * @return the comment
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_COMMENT_NULLABLE)
	String getCurrentComment();

	/**
	 * @return the list of protocol benefits
	 */
	@Valid
	@Nullable(false)
	List<BCiProtocolBenefitOTO> getCurrentProtocolBenefitList();

	/* Changed data */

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
	@Valid
	@Nullable(false)
	List<BCiProtocolPromoCodeOTO> getPromoCodeList();

	/**
	 * @return the comment
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.COMMENT_NULLABLE)
	String getComment();

	/**
	 * @return the list of protocol benefits
	 */
	@Valid
	@Nullable(false)
	List<BCiProtocolBenefitOTO> getProtocolBenefitList();

	/* Validation */

	/**
	 * @return the minimal valid since value; NULL represents no limitation
	 */
	Date getMinimalValidSince();

	/**
	 * @return the maximal valid since value; NULL represents no limitation
	 */
	Date getMaximalValidSince();

	/* Field securities */

	/**
	 * Indicates whether "promo code" field can be deleted or not
	 *
	 * @return permission level for promo code field deletion
	 */
	BCnPermissionLevel getPromoCodeDeletionPermissionLevel();

	/* Action securities */

	/**
	 * @return protocol request protocol data modification permission level
	 */
	BCnPermissionLevel getProtocolRequestProtocolDataModificationPermissionLevel();

}
