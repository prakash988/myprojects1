package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarPoolProfileEO}
 * </p>
 * <p>
 * Description: Protocol request car pool profile EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13.12.2020 21:46:00
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_PROFILE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_PROFILE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_PROFILE_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolRequestCarPoolProfileEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_PROFILE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_PROFILE_ENTITY.PROTOCOL_REQUEST_CAR_POOL_PROFILE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_PROFILE_ENTITY.PROTOCOL_REQUEST_CAR_POOL_PROFILE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_PROFILE_ENTITY.PROTOCOL_REQUEST_CAR_POOL_PROFILE_ID_NULLABLE, unique = true)
	private BCcDataId protocolRequestCarPoolProfileId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_PROFILE_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_PROFILE_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_PROFILE_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_PROFILE_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	private BCcProtocolRequestEO protocolRequest;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_PROFILE_ENTITY.TOTAL_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_PROFILE_ENTITY.TOTAL_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_PROFILE_ENTITY.TOTAL_CAR_COUNT_NULLABLE)
	private Integer totalCarCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_PROFILE_ENTITY.ZERO_TOTAL_COUNT_REASON_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_PROFILE_ENTITY.ZERO_TOTAL_COUNT_REASON_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_POOL_PROFILE_ENTITY.ZERO_TOTAL_COUNT_REASON_NULLABLE)
	private String zeroTotalCountReason;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_REQUEST_CAR_POOL_EO.PROTOCOL_REQUEST_CAR_POOL_PROFILE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolRequestCarPoolEO> protocolRequestCarPoolCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolRequestCarPoolProfileEO}
	 */
	public BCcProtocolRequestCarPoolProfileEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolRequestCarPoolProfileId();
	}

	/**
	 * @return protocol request dealer person ID
	 */
	public BCcDataId getProtocolRequestCarPoolProfileId() {
		return protocolRequestCarPoolProfileId;
	}

	/**
	 * @return protocol request
	 */
	public BCcProtocolRequestEO getProtocolRequest() {
		return protocolRequest;
	}

	/**
	 * @param aProtocolRequest protocol request
	 */
	public void setProtocolRequest(BCcProtocolRequestEO aProtocolRequest) {
		protocolRequest = aProtocolRequest;
	}

	/**
	 * @return the totalCarCount
	 */
	public Integer getTotalCarCount() {
		return totalCarCount;
	}

	/**
	 * @param aTotalCarCount the totalCarCount
	 */
	public void setTotalCarCount(Integer aTotalCarCount) {
		totalCarCount = aTotalCarCount;
	}

	/**
	 * @return the zeroTotalCountReason
	 */
	public String getZeroTotalCountReason() {
		return zeroTotalCountReason;
	}

	/**
	 * @param aZeroTotalCountReason the zeroTotalCountReason
	 */
	public void setZeroTotalCountReason(String aZeroTotalCountReason) {
		zeroTotalCountReason = aZeroTotalCountReason;
	}

	/**
	 * @return the protocolRequestCarPoolCollection
	 */
	public Collection<BCcProtocolRequestCarPoolEO> getProtocolRequestCarPoolCollection() {
		return protocolRequestCarPoolCollection;
	}
}
