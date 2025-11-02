package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyAwardType;
import com.bcpraha.prj.sdsc.bl.common.to.competition.trophy.BCiTrophyFieldItemOTO;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiCompetitionScope;

/**
 * <p>Title: {@link BCcSalesCompetitionDefaultCustomTrophyProvider}</p>
 * <p>Description: Sales competition default custom trophy provider</p>
 * <p>Copyright: Copyright (c) 2011 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 31.1.2011 12:10:51
 * @version $Rev: 2060 $
 *
 */

@Component(BCcSalesCompetitionDefaultCustomTrophyProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionDefaultCustomTrophyProvider extends BCcSalesCompetitionCustomTrophyProvider {

	public static final String BEAN_NAME = "salesCompetitionDefaultCustomTrophyProvider";
	
	/**
	 * Constructs {@link BCcSalesCompetitionDefaultCustomTrophyProvider}
	 * @param aTrophySaleEvaluationGroupId Identifier of trophy sale evaluation group 
	 * @param aConfiguration Trophy sale evaluation configuration
	 */
	public BCcSalesCompetitionDefaultCustomTrophyProvider(
			BCcDataId aTrophySaleEvaluationGroupId,
			BCiSalesCompetitionTrophySaleEvaluationConfiguration aConfiguration) {
		super(aTrophySaleEvaluationGroupId, aConfiguration);
	}

	@Override
	protected BCiTrophyFieldItemOTO resolveTrophyAwardField(
			BCiCompetitionScope aCompetitionScope,
			Boolean aFirstField,
			BCcTrophyStepDefinition aTrophyStepDefinition,
			BCnTrophyAwardType aTrophyAwardType) {
		return null;
	}
}
