package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolValidityUpdateMassModificationEO}
 * </p>
 * <p>
 * Description: The protocol validity update mass modification EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13.12.2020 21:55:00
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_VALIDITY_UPDATE_MASS_MODIFICATION_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DPR_PROTOCOL_VALIDITY_UPDATE_MASS_MODIFICATION_ENTITY.PROTOCOL_MASS_OPERATION_ID_FIELD_NAME)
public class BCcProtocolValidityUpdateMassModificationEO extends BCcProtocolMassOperationEO {

	@Nullable(BCcgMetadata.DPR_PROTOCOL_VALIDITY_UPDATE_MASS_MODIFICATION_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_VALIDITY_UPDATE_MASS_MODIFICATION_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_VALIDITY_UPDATE_MASS_MODIFICATION_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	/**
	 * Constructs {@link BCcProtocolValidityUpdateMassModificationEO}
	 */
	public BCcProtocolValidityUpdateMassModificationEO() {
		super();
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

}
