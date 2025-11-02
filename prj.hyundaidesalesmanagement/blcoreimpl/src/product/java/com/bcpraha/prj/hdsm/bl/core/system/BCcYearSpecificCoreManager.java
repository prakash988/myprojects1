package com.bcpraha.prj.hdsm.bl.core.system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.BCiAbstractFbcVfwPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.fbcvfwplaner2021.BCiFbcVfwPlaner2021Core;
import com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.fbcvfwplaner2022.BCiFbcVfwPlaner2022Core;
import com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.fbcvfwplaner2023.BCiFbcVfwPlaner2023Core;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.BCiAbstractLwPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2019.BCiLwPlaner2019Core;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2020.BCiLwPlaner2020Core;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2021.BCiLwPlaner2021Core;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2022.BCiLwPlaner2022Core;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2023.BCiLwPlaner2023Core;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwfillialenplaner.BCiAbstractVfwFillialenPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.BCiAbstractVfwPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.vfwplaner2019.BCiVfwPlaner2019Core;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.vfwplaner2020.BCiVfwPlaner2020Core;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.vfwplaner2021.BCiVfwPlaner2021Core;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.vfwplaner2022.BCiVfwPlaner2022Core;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.vfwplaner2023.BCiVfwPlaner2023Core;

/**
 * <p>
 * Title: {@link BCcYearSpecificCoreManager}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 29.05.2020 9:10
 */
@Service
public class BCcYearSpecificCoreManager implements BCiYearSpecificCoreManager {

	@Autowired
	private BCiLwPlaner2019Core lwPlaner2019Core;

	@Autowired
	private BCiLwPlaner2020Core lwPlaner2020Core;

	@Autowired
	private BCiLwPlaner2021Core lwPlaner2021Core;

	@Autowired
	private BCiLwPlaner2022Core lwPlaner2022Core;

	@Autowired
	private BCiLwPlaner2023Core lwPlaner2023Core;

	@Autowired
	private BCiVfwPlaner2019Core vfwPlaner2019Core;

	@Autowired
	private BCiVfwPlaner2020Core vfwPlaner2020Core;

	@Autowired
	private BCiVfwPlaner2021Core vfwPlaner2021Core;

	@Autowired
	private BCiVfwPlaner2022Core vfwPlaner2022Core;

	@Autowired
	private BCiVfwPlaner2023Core vfwPlaner2023Core;

	@Autowired
	private BCiFbcVfwPlaner2021Core fbcVfwPlaner2021Core;

	@Autowired
	private BCiFbcVfwPlaner2022Core fbcVfwPlaner2022Core;

	@Autowired
	private BCiFbcVfwPlaner2023Core fbcVfwPlaner2023Core;

	@Autowired
	private BCiAbstractVfwFillialenPlanerCore vfwFillialenPlanerCore;

	@Override
	public BCiAbstractLwPlanerCore getLwPlanerCore(Integer aJahr) {
		switch (aJahr) {
		case 2019:
			return lwPlaner2019Core;
		case 2020:
			return lwPlaner2020Core;
		case 2021:
			return lwPlaner2021Core;
		case 2022:
			return lwPlaner2022Core;
		case 2023:
			return lwPlaner2023Core;
		default:
			throw new IllegalStateException("Not supported year!");
		}
	}

	@Override
	public BCiAbstractVfwPlanerCore getVfwPlanerCore(Integer aJahr) {
		switch (aJahr) {
		case 2019:
			return vfwPlaner2019Core;
		case 2020:
			return vfwPlaner2020Core;
		case 2021:
			return vfwPlaner2021Core;
		case 2022:
			return vfwPlaner2022Core;
		case 2023:
			return vfwPlaner2023Core;
		default:
			throw new IllegalStateException("Not supported year!");
		}
	}

	@Override
	public BCiAbstractFbcVfwPlanerCore getFbcVfwPlanerCore(Integer aJahr) {
		switch (aJahr) {
		case 2021:
			return fbcVfwPlaner2021Core;
		case 2022:
			return fbcVfwPlaner2022Core;
		case 2023:
			return fbcVfwPlaner2023Core;
		default:
			throw new IllegalStateException("Not supported year!");
		}
	}

}