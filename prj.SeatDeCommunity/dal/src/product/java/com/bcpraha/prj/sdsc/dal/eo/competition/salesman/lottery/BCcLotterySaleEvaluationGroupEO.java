package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcLotterySaleEvaluationGroupEO}</p>
 * <p>Description: Lottery sale evaluation group EO</p>
 * <p>Copyright: Copyright (c) 2012 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 10.9.2012 14:00:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_LOTTERY_SE_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_LOTTERY_SE_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_LOTTERY_SE_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcLotterySaleEvaluationGroupEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_LOTTERY_SE_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_LOTTERY_SE_GROUP_ENTITY.LOTTERY_SE_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_LOTTERY_SE_GROUP_ENTITY.LOTTERY_SE_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_SE_GROUP_ENTITY.LOTTERY_SE_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId lotterySaleEvaluationGroupId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_SE_GROUP_ENTITY.LOTTERY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_SE_GROUP_ENTITY.LOTTERY_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_SE_GROUP_ENTITY.LOTTERY_ID_NULLABLE)
	private BCcLotteryEO lottery;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_SE_GROUP_ENTITY.SALE_EVALUATION_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_SE_GROUP_ENTITY.SALE_EVALUATION_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_SE_GROUP_ENTITY.SALE_EVALUATION_GROUP_ID_NULLABLE)
	private BCcSaleEvaluationGroupEO saleEvaluationGroup;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTRA_LOTTERY_TICKET_DEFINITION_EO.LOTTERY_SALE_EVALUATION_GROUP, fetch = FetchType.LAZY)
	private final Collection<BCcExtraLotteryTicketDefinitionEO> fExtraLotteryTicketDefinitionCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcLotterySaleEvaluationGroupEO}
	 */
	public BCcLotterySaleEvaluationGroupEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getLotterySaleEvaluationGroupId();
	}

	/**
	 * @return the trophySaleEvaluationGroupId
	 */
	public BCcDataId getLotterySaleEvaluationGroupId() {
		return lotterySaleEvaluationGroupId;
	}

	/**
	 * @return the trophy
	 */
	public BCcLotteryEO getLottery() {
		return lottery;
	}

	/**
	 * @param aLottery the trophy to set
	 */
	public void setLottery(BCcLotteryEO aLottery) {
		lottery = aLottery;
	}

	/**
	 * Gets identifier of the lottery
	 *
	 * @return identifier of the lottery
	 */
	public BCcDataId getLotteryId() {
		if (lottery == null) {
			return null;
		}
		else {
			return lottery.getLotteryId();
		}
	}

	/**
	 * @return the saleEvaluationGroup
	 */
	public BCcSaleEvaluationGroupEO getSaleEvaluationGroup() {
		return saleEvaluationGroup;
	}

	/**
	 * @param aSaleEvaluationGroup the saleEvaluationGroup to set
	 */
	public void setSaleEvaluationGroup(BCcSaleEvaluationGroupEO aSaleEvaluationGroup) {
		saleEvaluationGroup = aSaleEvaluationGroup;
	}

	/**
	 * @return the extraLotteryTicketDefinitionCollection
	 */
	public Collection<BCcExtraLotteryTicketDefinitionEO> getExtraLotteryTicketDefinitionCollection() {
		return fExtraLotteryTicketDefinitionCollection;
	}

}
