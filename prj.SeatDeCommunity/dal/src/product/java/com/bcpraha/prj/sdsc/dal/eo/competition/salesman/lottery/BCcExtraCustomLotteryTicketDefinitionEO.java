package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcExtraCustomLotteryTicketDefinitionEO}</p>
 * <p>Description: Extra custom lottery ticket definition EO</p>
 * <p>Copyright: Copyright (c) 2012 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 10.9.2012 16:16:23
 */
@Entity
@Table(name = BCcgMetadata.DSC_EXTRA_CUSTOM_LT_DEF_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DSC_EXTRA_CUSTOM_LT_DEF_ENTITY.EXTRA_LT_DEF_ID_FIELD_NAME)
public class BCcExtraCustomLotteryTicketDefinitionEO extends BCcExtraLotteryTicketDefinitionEO {

	@Column(name = BCcgMetadata.DSC_EXTRA_CUSTOM_LT_DEF_ENTITY.CUSTOM_EXTRA_LT_CODE_FIELD_NAME, nullable = BCcgMetadata.DSC_EXTRA_CUSTOM_LT_DEF_ENTITY.CUSTOM_EXTRA_LT_CODE_NULLABLE, length = BCcgMetadata.DSC_EXTRA_CUSTOM_LT_DEF_ENTITY.CUSTOM_EXTRA_LT_CODE_LENGTH)
	private String customExtraLotteryTicketCode;

	/**
	 * @return the customExtraLotteryTicketCode
	 */
	public String getCustomExtraLotteryTicketCode() {
		return customExtraLotteryTicketCode;
	}

	/**
	 * @param aCustomExtraLotteryTicketCode the customExtraLotteryTicketCode to set
	 */
	public void setCustomExtraLotteryTicketCode(String aCustomExtraLotteryTicketCode) {
		customExtraLotteryTicketCode = aCustomExtraLotteryTicketCode;
	}

}
