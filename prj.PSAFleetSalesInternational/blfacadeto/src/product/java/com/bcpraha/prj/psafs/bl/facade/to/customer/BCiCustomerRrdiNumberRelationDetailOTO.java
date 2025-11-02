package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>Title: {@link BCiCustomerRrdiNumberRelationDetailOTO}</p>
 * <p>Description: Customer RRDI number item OTO</p>
 * <p>Copyright: Copyright (c) 2020 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 22.10.2020 23:33:10
 */

@PlTO
public interface BCiCustomerRrdiNumberRelationDetailOTO extends BCiOutputDataObject, BCiMarketMandantContextAwareOTO, BCiVersionable {

	/**
	 * @return the customer RRDI number id
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CUSTOMER_RRDI_NUMBER_ID_NULLABLE)
	BCcDataId getCustomerRrdiNumberId();

	/**
	 * @return the identifier of the customer
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return the rrdiNumber
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.RRDI_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.RRDI_NUMBER_LENGTH)
	String getRrdiNumber();

	/**
	 * @return the fiscalCode
	 */
	@Nullable(BCcgTOConstraintMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_FISCAL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_FISCAL_LENGTH)
	String getFiscalCode();

	/**
	 * @return the commercialName
	 */
	@Nullable(BCcgTOConstraintMetadata.ESY_ARCAD_ACTOR_ENTITY.NOM_COMMERCIAL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.ESY_ARCAD_ACTOR_ENTITY.NOM_COMMERCIAL_LENGTH)
	String getCommercialName();

	/**
	 * @return the shortName
	 */
	@Nullable(BCcgTOConstraintMetadata.ESY_ARCAD_ACTOR_ENTITY.MOT_DIRECTEUR_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.ESY_ARCAD_ACTOR_ENTITY.MOT_DIRECTEUR_LENGTH)
	String getShortName();

	/**
	 * @return the street
	 */
	@Nullable(BCcgTOConstraintMetadata.ESY_ARCAD_ACTOR_ENTITY.RUE_PRINC_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.ESY_ARCAD_ACTOR_ENTITY.RUE_PRINC_LENGTH)
	String getStreet();

	/**
	 * @return the city
	 */
	@Nullable(BCcgTOConstraintMetadata.ESY_ARCAD_ACTOR_ENTITY.VILLE_PRINC_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.ESY_ARCAD_ACTOR_ENTITY.VILLE_PRINC_LENGTH)
	String getCity();

	/**
	 * @return the zip
	 */
	@Nullable(BCcgTOConstraintMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_POSTAL_PRINC_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.ESY_ARCAD_ACTOR_ENTITY.CODE_POSTAL_PRINC_LENGTH)
	String getZip();

	/**
	 * @return the rrdiTerminatedAt
	 */
	@Nullable(BCcgTOConstraintMetadata.ESY_ARCAD_ACTOR_ENTITY.DATE_RES_NULLABLE)
	Date getRrdiTerminatedAt();

	/**
	 * @return the createdAt
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return the active
	 */
	boolean isActive();

	/**
	 * @return is rrdi number shared
	 */
	boolean isRrdiNumberShared();

	/* Data for the creation */

	/**
	 * @return the optional message for "search" UC.
	 */
	String getMessage();

	/**
	 * @return the identifier of already linked customer to the given RRDI number
	 */
	BCcDataId getLinkedCustomerId();

	/* Action securities */

	/**
	 * Indicates whether already linked customer can be seen or not
	 *
	 * @return permission level for the showing the linked customer resp. already linked "RRDI number"
	 */
	BCnPermissionLevel getViewLinkedCustomerPermissionLevel();

	/**
	 * Indicates whether "RRDI number relation" can be deactivated or not
	 *
	 * @return permission level for the "RRDI number relation" deactivation
	 */
	BCnPermissionLevel getViewSharedCustomerRrdiNumberWarningPermissionLevel();

	/**
	 * Indicates whether "RRDI number relation" can be deactivated or not
	 *
	 * @return permission level for the "RRDI number relation" deactivation
	 */
	BCnPermissionLevel getCustomerRrdiNumberRelationDeactivationPermissionLevel();

}
