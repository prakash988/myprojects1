package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolUpdateMassModificationEO}
 * </p>
 * <p>
 * Description: The protocol update mass modification EO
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
@Table(name = BCcgMetadata.DPR_PROTOCOL_UPDATE_MASS_MODIFICATION_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DPR_PROTOCOL_UPDATE_MASS_MODIFICATION_ENTITY.PROTOCOL_MASS_OPERATION_ID_FIELD_NAME)
public class BCcProtocolUpdateMassModificationEO extends BCcProtocolMassOperationEO {

	@Nullable(BCcgMetadata.DPR_PROTOCOL_UPDATE_MASS_MODIFICATION_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_UPDATE_MASS_MODIFICATION_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_UPDATE_MASS_MODIFICATION_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_UPDATE_MASS_MODIFICATION_ENTITY.ORIGINAL_VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_UPDATE_MASS_MODIFICATION_ENTITY.ORIGINAL_VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_UPDATE_MASS_MODIFICATION_ENTITY.ORIGINAL_VALID_SINCE_NULLABLE)
	private Date originalValidSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_UPDATE_MASS_MODIFICATION_ENTITY.INTERNAL_COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_UPDATE_MASS_MODIFICATION_ENTITY.INTERNAL_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_UPDATE_MASS_MODIFICATION_ENTITY.INTERNAL_COMMENT_NULLABLE)
	private String internalComment;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_EO.PROTOCOL_MASS_OPERATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_EO.SORT_ORDER)
	private final Collection<BCcProtocolMassModificationCarModelEO> protocolMassModificationCarModelCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolUpdateMassModificationEO}
	 */
	public BCcProtocolUpdateMassModificationEO() {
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
	 * @return the originalValidSince
	 */
	public Date getOriginalValidSince() {
		return originalValidSince;
	}

	/**
	 * @param aOriginalValidSince the originalValidSince
	 */
	public void setOriginalValidSince(Date aOriginalValidSince) {
		originalValidSince = aOriginalValidSince;
	}

	/**
	 * @return the internalComment
	 */
	public String getInternalComment() {
		return internalComment;
	}

	/**
	 * @param aInternalComment the internalComment
	 */
	public void setInternalComment(String aInternalComment) {
		internalComment = aInternalComment;
	}

	/**
	 * @return the protocolMassModificationCarModelCollection
	 */
	public Collection<BCcProtocolMassModificationCarModelEO> getProtocolMassModificationCarModelCollection() {
		return protocolMassModificationCarModelCollection;
	}

}
