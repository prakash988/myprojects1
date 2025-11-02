package com.bcpraha.prj.hdsm.bl.core.anfrage;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonTOHelper;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdAnfrageBezugLwCheckTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdAnfrageBezugPramienAntragCheckTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdAnfrageBezugVfwCheckTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageBezugLwCheckTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageBezugPramienAntragCheckTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageBezugVfwCheckTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdAnfrageBezugLwCheckTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdAnfrageBezugPramienAntragCheckTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdAnfrageBezugVfwCheckTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdAnfrageBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCcAnfrageTOHelper}
 * </p>
 * <p>
 * Description: AnfrageTOHelper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 22-05-2023 12:39
 */
@Service
public class BCcAnfrageTOHelper extends BCcCommonTOHelper implements BCiAnfrageTOHelper {
	@Override
	public BCigdAnfrageBrowseViewOTO fillBrowseOTO(
			BCigdAnfrageBrowseViewOTO aAnfrageBrowseViewOTO,
			List<BCiAnfrageBrowseViewItemOTO> aBrowseItemList,
			Long aTotalCount) {
		aAnfrageBrowseViewOTO.setTotalCount(aTotalCount);
		aAnfrageBrowseViewOTO.setData(aBrowseItemList);

		return aAnfrageBrowseViewOTO;
	}

	@Override
	public BCiAnfrageBezugPramienAntragCheckTO initializeBezugVorgangCheckTo(final String aFgn, final Long aIdHaendler) {
		BCigdAnfrageBezugPramienAntragCheckTO item = new BCcgdAnfrageBezugPramienAntragCheckTO();

		item.setFgn(aFgn);
		item.setIdHandler(aIdHaendler);

		return item;
	}

	@Override
	public BCiAnfrageBezugVfwCheckTO initializeBezugVfwCheckTo(Integer aJahr, String aModellSetName) {
		BCigdAnfrageBezugVfwCheckTO item=new BCcgdAnfrageBezugVfwCheckTO();
		item.setJahr(aJahr);
    item.setModellSetName(aModellSetName);
		return item;
	}

	@Override
	public BCiAnfrageBezugLwCheckTO initializeBezugLwCheckTo(Integer aJahr, String aModellSetName) {
		BCigdAnfrageBezugLwCheckTO item=new BCcgdAnfrageBezugLwCheckTO();
		item.setJahr(aJahr);
		item.setModellSetName(aModellSetName);
		return item;
	}

}

	

