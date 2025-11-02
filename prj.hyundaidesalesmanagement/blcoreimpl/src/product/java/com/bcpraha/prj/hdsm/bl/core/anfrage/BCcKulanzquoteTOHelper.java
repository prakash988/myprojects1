package com.bcpraha.prj.hdsm.bl.core.anfrage;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonTOHelper;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiKulanzquoteBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdKulanzquoteBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCcKulanzquoteTOHelper}
 * </p>
 * <p>
 * Description: Kulanzquote TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 29-05-2023 09:57
 */
@Service
public class BCcKulanzquoteTOHelper extends BCcCommonTOHelper implements BCiKulanzquoteTOHelper{
	@Override
	public BCigdKulanzquoteBrowseViewOTO fillBrowseOTO(
			BCigdKulanzquoteBrowseViewOTO aKulanzquoteBrowseViewOTO, List<BCiKulanzquoteBrowseViewItemOTO> aBrowseItemList, Long aTotalCount) {
		aKulanzquoteBrowseViewOTO.setTotalCount(aTotalCount);
		aKulanzquoteBrowseViewOTO.setData(aBrowseItemList);

		return aKulanzquoteBrowseViewOTO;
	}
}
