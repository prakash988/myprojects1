package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcExtraRankingLotteryTicketDefinitionEO}</p>
 * <p>Description: Extra ranking lottery ticket definition EO</p>
 * <p>Copyright: Copyright (c) 2012 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 10.9.2012 16:16:23
 * @version $Rev: 2526 $
 *
 */
@Entity
@Table(name= BCcgMetadata.DSC_EXTRA_RANKING_LT_DEF_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name= BCcgMetadata.DSC_EXTRA_RANKING_LT_DEF_ENTITY.EXTRA_LT_DEF_ID_FIELD_NAME)
public class BCcExtraRankingLotteryTicketDefinitionEO extends BCcExtraLotteryTicketDefinitionEO {

	@Column(name = BCcgMetadata.DSC_EXTRA_RANKING_LT_DEF_ENTITY.TOP_SALESMEN_COUNT_FIELD_NAME, nullable = BCcgMetadata.DSC_EXTRA_RANKING_LT_DEF_ENTITY.TOP_SALESMEN_COUNT_NULLABLE)
	private Integer topSalesmenCount;

	/**
	 * @return the topSalesmenCount
	 */
	public Integer getTopSalesmenCount() {
		return topSalesmenCount;
	}
	
	/**
	 * @param aTopSalesmenCount the topSalesmenCount to set
	 */
	public void setTopSalesmenCount(Integer aTopSalesmenCount) {
		topSalesmenCount = aTopSalesmenCount;
	}
	
	
}
