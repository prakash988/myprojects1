package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.OneToMany;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolAddLeaserMassModificationEO}
 * </p>
 * <p>
 * Description: The protocol add leaser mass modification EO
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
@Table(name = BCcgMetadata.DPR_PROTOCOL_ADD_LEASER_MASS_MODIFICATION_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DPR_PROTOCOL_ADD_LEASER_MASS_MODIFICATION_ENTITY.PROTOCOL_MASS_OPERATION_ID_FIELD_NAME)
public class BCcProtocolAddLeaserMassModificationEO extends BCcProtocolMassOperationEO {

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ADD_LEASER_MASS_MODIFICATION_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ADD_LEASER_MASS_MODIFICATION_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ADD_LEASER_MASS_MODIFICATION_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ADD_LEASER_MASS_MODIFICATION_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ADD_LEASER_MASS_MODIFICATION_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ADD_LEASER_MASS_MODIFICATION_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_MASS_MODIFICATION_LEASER_EO.PROTOCOL_MASS_OPERATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolMassModificationLeaserEO> protocolMassModificationLeaserCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolAddLeaserMassModificationEO}
	 */
	public BCcProtocolAddLeaserMassModificationEO() {
		super();
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince the validSince
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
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

	/**
	 * @return the protocolMassModificationLeaserCollection
	 */
	public Collection<BCcProtocolMassModificationLeaserEO> getProtocolMassModificationLeaserCollection() {
		return protocolMassModificationLeaserCollection;
	}

}
