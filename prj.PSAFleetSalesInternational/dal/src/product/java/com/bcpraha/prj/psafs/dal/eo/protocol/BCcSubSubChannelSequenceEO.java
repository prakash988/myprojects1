package com.bcpraha.prj.psafs.dal.eo.protocol;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSubSubChannelSequenceEO}
 * </p>
 * <p>
 * Description: sub sub channel sequence EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 05.05.2023 22:03
 */
@Entity
@Table(name = BCcgMetadata.DPR_SUB_SUB_CHANNEL_SEQUENCE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_SUB_SUB_CHANNEL_SEQUENCE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_SUB_SUB_CHANNEL_SEQUENCE_ENTITY.SEQUENCE_NAME)
})
public class BCcSubSubChannelSequenceEO extends BCcCommonPersistentEO implements BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_SUB_SUB_CHANNEL_SEQUENCE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_SUB_SUB_CHANNEL_SEQUENCE_ENTITY.SUB_SUB_CHANNEL_SEQUENCE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_SUB_SUB_CHANNEL_SEQUENCE_ENTITY.SUB_SUB_CHANNEL_SEQUENCE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SUB_SUB_CHANNEL_SEQUENCE_ENTITY.SUB_SUB_CHANNEL_SEQUENCE_ID_NULLABLE, unique = true)
	private BCcDataId subSubChannelSequenceId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SUB_SUB_CHANNEL_SEQUENCE_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SUB_SUB_CHANNEL_SEQUENCE_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SUB_SUB_CHANNEL_SEQUENCE_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.DPR_SUB_SUB_CHANNEL_SEQUENCE_ENTITY.NEXT_SUB_SUB_CHANNEL_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_SUB_SUB_CHANNEL_SEQUENCE_ENTITY.NEXT_SUB_SUB_CHANNEL_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DPR_SUB_SUB_CHANNEL_SEQUENCE_ENTITY.NEXT_SUB_SUB_CHANNEL_NUMBER_NULLABLE)
	private Integer nextSubSubChannelNumber;

	/**
	 * Constructs {@link BCcSubSubChannelSequenceEO}
	 */
	public BCcSubSubChannelSequenceEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getSubSubChannelSequenceId();
	}

	/**
	 * @return the subSubChannelSequenceId
	 */
	public BCcDataId getSubSubChannelSequenceId() {
		return subSubChannelSequenceId;
	}

	/**
	 * @return the market
	 */
	@Override
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}

	/**
	 * @return the nextSubSubChannelNumber
	 */
	public Integer getNextSubSubChannelNumber() {
		return nextSubSubChannelNumber;
	}

	/**
	 * @param aNextSubSubChannelNumber the nextSubSubChannelNumber
	 */
	public void setNextSubSubChannelNumber(Integer aNextSubSubChannelNumber) {
		nextSubSubChannelNumber = aNextSubSubChannelNumber;
	}
}
