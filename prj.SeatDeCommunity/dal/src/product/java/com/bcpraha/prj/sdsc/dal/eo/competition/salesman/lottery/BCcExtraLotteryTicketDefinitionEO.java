package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnExtraLotteryTicketType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcExtraLotteryTicketTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExtraLotteryTicketDefinitionEO}
 * </p>
 * <p>
 * Description: Extra lottery ticket definition EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2012 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 10.9.2012 14:35:58
 */

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = BCcgMetadata.DSC_EXTRA_LT_DEF_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_EXTRA_LT_DEF_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_EXTRA_LT_DEF_ENTITY.SEQUENCE_NAME)
})
public abstract class BCcExtraLotteryTicketDefinitionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_EXTRA_LT_DEF_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_EXTRA_LT_DEF_ENTITY.EXTRA_LT_DEF_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_EXTRA_LT_DEF_ENTITY.EXTRA_LT_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_EXTRA_LT_DEF_ENTITY.EXTRA_LT_DEF_ID_NULLABLE, unique = true)
	private BCcDataId extraLotteryTicketDefinitionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_EXTRA_LT_DEF_ENTITY.LOTTERY_SE_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_EXTRA_LT_DEF_ENTITY.LOTTERY_SE_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_EXTRA_LT_DEF_ENTITY.LOTTERY_SE_GROUP_ID_NULLABLE)
	private BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroup;

	@Column(name = BCcgMetadata.DSC_EXTRA_LT_DEF_ENTITY.EXTRA_LOTTERY_TICKET_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSC_EXTRA_LT_DEF_ENTITY.EXTRA_LOTTERY_TICKET_TYPE_NULLABLE, length = BCcgMetadata.DSC_EXTRA_LT_DEF_ENTITY.EXTRA_LOTTERY_TICKET_TYPE_LENGTH)
	@Type(type = BCcExtraLotteryTicketTypeEnumUserType.PATH)
	private BCnExtraLotteryTicketType extraLotteryTicketType;

	@Column(name = BCcgMetadata.DSC_EXTRA_LT_DEF_ENTITY.COINS_FIELD_NAME, nullable = BCcgMetadata.DSC_EXTRA_LT_DEF_ENTITY.COINS_NULLABLE)
	private Integer coins;

	@Column(name = BCcgMetadata.DSC_EXTRA_LT_DEF_ENTITY.LOTTERY_TICKETS_FIELD_NAME, nullable = BCcgMetadata.DSC_EXTRA_LT_DEF_ENTITY.LOTTERY_TICKETS_NULLABLE)
	private Integer lotteryTickets;

	/**
	 * Constructs {@link BCcExtraLotteryTicketDefinitionEO}
	 */
	public BCcExtraLotteryTicketDefinitionEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getExtraLotteryTicketDefinitionId();
	}

	/**
	 * @return the extraLotteryTicketDefinitionId
	 */
	public BCcDataId getExtraLotteryTicketDefinitionId() {
		return extraLotteryTicketDefinitionId;
	}

	/**
	 * @return the lotterySaleEvaluationGroup
	 */
	public BCcLotterySaleEvaluationGroupEO getLotterySaleEvaluationGroup() {
		return lotterySaleEvaluationGroup;
	}

	/**
	 * @param aLotterySaleEvaluationGroup the lotterySaleEvaluationGroup to set
	 */
	public void setLotterySaleEvaluationGroup(BCcLotterySaleEvaluationGroupEO aLotterySaleEvaluationGroup) {
		lotterySaleEvaluationGroup = aLotterySaleEvaluationGroup;
	}

	/**
	 * @return the extraLotteryTicketType
	 */
	public BCnExtraLotteryTicketType getExtraLotteryTicketType() {
		return extraLotteryTicketType;
	}

	/**
	 * @param aExtraLotteryTicketType the extraLotteryTicketType to set
	 */
	public void setExtraLotteryTicketType(BCnExtraLotteryTicketType aExtraLotteryTicketType) {
		extraLotteryTicketType = aExtraLotteryTicketType;
	}

	/**
	 * @return the coins
	 */
	public Integer getCoins() {
		return coins;
	}

	/**
	 * @param aCoins the coins to set
	 */
	public void setCoins(Integer aCoins) {
		coins = aCoins;
	}

	/**
	 * @return the lotteryTickets
	 */
	public Integer getLotteryTickets() {
		return lotteryTickets;
	}

	/**
	 * @param aLotteryTickets the lotteryTickets to set
	 */
	public void setLotteryTickets(Integer aLotteryTickets) {
		lotteryTickets = aLotteryTickets;
	}

}
