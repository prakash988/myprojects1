/**
 * Planer Ausnahmegenehmigung Dialog Controller
 *
 * @author Ladislav Solana
 * @since 21-Feb-19
 */
Ext.define('HDSM.view.planer.detail.PlanerAusnahmegenehmigungDialogController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmPlanerAusnahmegenehmigungDialogController',
	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.RequestUtils',
		'BC.utils.RecordUtils',
		'HDSM.EnumMetadata',
		'HDSM.modelGen.planer.PlanerRequestITOModel',
		'HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungITOModel',
		'HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungOTOModel'
	],

	onRender: function () {
		const vm = this.getViewModel();
		const ausnahmegenehmigungMode = vm.get('ausnahmegenehmigungMode');
		if (ausnahmegenehmigungMode === BC.utils.BehaviorUtils.modes.create) {
			const stichtagmessungInAusnahmebedingungSupported = vm.get('stichtagmessungInAusnahmebedingungSupported');
			if (stichtagmessungInAusnahmebedingungSupported) {
				this.readStichtagmessung(null);
			}
		} else if (ausnahmegenehmigungMode === BC.utils.BehaviorUtils.modes.view) {
			this.setBehaviorForSaveButton(BC.utils.BehaviorUtils.behaviors.HIDDEN);
			this.readAusnahmegenehmigungData();
		}
	},

	readStichtagmessung: function (idStichtagmessungToInclude) {
		const me = this;
		const view = this.getView();
		const vm = this.getViewModel();
		const planerName = me.getViewModel().get('planerName');
		/** @type {HDSM.planer.detail.PlanerBasicInfoOTO} */
		const headerData = vm.get('headerData');
		/**@type {HDSM.planer.PlanerRequestITO}*/
		const params =
			BC.utils.RecordUtils.getByTOMetadata(headerData.haendlerBasicInfo, HDSM.modelGen.planer.PlanerRequestITOModel.metadata);
		let url = `${planerName}/readStichtagmessung.json`;
		if (idStichtagmessungToInclude) {
			params.idStichtagmessungToInclude = idStichtagmessungToInclude;
			url = `${planerName}/readStichtagmessungWithId.json`;
		}
		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				/**@type {HDSM.planer.detail.PlanerAusnahmegenehmigungStichtagmessungOTO}*/
				const data = result.data;
				const disableForAllModeBehavior = BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
				if (result.success && data) {
					if (data.stichtagmessung) {
						const ausnahmegenehmigungMode = vm.get('ausnahmegenehmigungMode');
						const stichtagmessungList = me.createFormattedDataForZeitraumStore(data.stichtagmessung);
						if (data.defaultIdStichtagmessung) {
							const zeitraum = me.findZeitraumFromStichtagmessung(stichtagmessungList, data.defaultIdStichtagmessung);
							me.setZeitraumsAndStores(zeitraum, zeitraum, stichtagmessungList, stichtagmessungList);
						} else {
							if (stichtagmessungList.length > 0) {
								if (ausnahmegenehmigungMode === BC.utils.BehaviorUtils.modes.create) {
									const index = stichtagmessungList.length - 1;
									me.setZeitraumsAndStores(
										stichtagmessungList[index], stichtagmessungList[index], stichtagmessungList, stichtagmessungList
									);
								} else if (ausnahmegenehmigungMode === BC.utils.BehaviorUtils.modes.edit) {
									const savedZeitraum = vm.get('savedZeitraumForStichtagMessung');
									me.setZeitraumsAndStores(
										savedZeitraum, savedZeitraum, stichtagmessungList, stichtagmessungList
									);
								}
							} else {
								me.setModeBehaviorForStichtags(disableForAllModeBehavior, disableForAllModeBehavior);
							}
						}
					} else {
						me.setModeBehaviorForStichtags(disableForAllModeBehavior, disableForAllModeBehavior);
					}
				}
				view.setLoading(false);
			})
			.done();
	},
	readAusnahmegenehmigungData: function () {
		const me = this;
		const vm = this.getViewModel();
		const view = this.getView();
		const planerName = me.getViewModel().get('planerName');
		const params = {
			idAusnahmegenehmigung: vm.get('idAusnahmegenehmigung')
		};
		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: `${planerName}/readAusnahmegenehmigung.json`,
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				/**@type {HDSM.planer.detail.PlanerAusnahmegenehmigungOTO}*/
				const data = result.data;
				if (result.success && data) {
					vm.set('ausnahmegenehmigungData', data);
					const stichtagmessungInAusnahmebedingungSupported = vm.get('stichtagmessungInAusnahmebedingungSupported');
					if (stichtagmessungInAusnahmebedingungSupported &&
						data.stichtagmessungVon.idStichtagmessung !== null && data.stichtagmessungBis.idStichtagmessung !== null) {
						const zeitraumVon = me.createFormattedDataForZeitraumStore([data.stichtagmessungVon]);
						const zeitraumBis = me.createFormattedDataForZeitraumStore([data.stichtagmessungBis]);
						vm.set('savedZeitraumForStichtagMessung', zeitraumVon[0]);
						me.setZeitraumsAndStores(zeitraumVon[0], zeitraumBis[0], zeitraumVon, zeitraumBis);
						vm.set('idStichtagmessungToInclude', zeitraumVon[0].idStichtagmessung)
					}
					me.setModeBehaviorForBegruendung();
				}
				view.setLoading(false);
			})
			.done();
	},

	onSave: function (btn) {
		const me = this;
		const dlg = this.getView();
		const vm = this.getViewModel();
		const planerName = me.getViewModel().get('planerName');
		const view = this.getView();
		const form = view.lookupReference('detailForm');

		if (form.isValid()) {

			let url;
			if (vm.get('ausnahmegenehmigungMode') === BC.utils.BehaviorUtils.modes.edit) {
				url = `${planerName}/modifyPlanerAusnahmegenehmigung.json`;
			} else if (vm.get('ausnahmegenehmigungMode') === BC.utils.BehaviorUtils.modes.create) {
				url = `${planerName}/createPlanerAusnahmegenehmigung.json`;
			}

			dlg.setLoading(true);
			BC.utils.RequestUtils
				.ajax({
					url: url,
					tContext: vm.get('tContext'),
					params: me.getParams()
				})
				.then(function (result) {
					if (result.success) {
						btn.up('hdsmPlanerDetailTab').getController().onRefresh();
						const detailTabBody = btn.up('hdsmPlanerDetailTab').down('hdsmPlanerDetailBody');
						const type = vm.get('currentAusnahmegenehmigungDataType');
						me.setActiveDetailTab(detailTabBody, type);
						dlg.destroy();
					}
				}).always(dlg.setLoading.bind(dlg, false))
				.done();

		}
	},

	/**
	 * get params for save and modify Ausnahmegenehmigung
	 * @returns {*}
	 */
	getParams: function () {
		const vm = this.getViewModel();
		const ausnahmegenehmigungData = vm.get('ausnahmegenehmigungData');
		/** @type HDSM.planer.detail.PlanerAusnahmegenehmigungITO */
		const params =
			BC.utils.RecordUtils.getByTOMetadata(
				ausnahmegenehmigungData, HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungITOModel.metadata
			);
		params.idHaendler = vm.get('idHaendler');
		const stichtagmessungInAusnahmebedingungSupported = vm.get('stichtagmessungInAusnahmebedingungSupported');
		if (stichtagmessungInAusnahmebedingungSupported) {
			const zeitraumVon = vm.get('zeitraumVon');
			const zeitraumBis = vm.get('zeitraumBis');
			if (zeitraumBis && zeitraumVon) {
				// bad design, in single data property is simple or object value
				params.idStichtagmessungVon = zeitraumVon.idStichtagmessung ? zeitraumVon.idStichtagmessung : zeitraumVon;
				params.idStichtagmessungBis = zeitraumBis.idStichtagmessung ? zeitraumBis.idStichtagmessung : zeitraumBis;
			}
		}
		return BC.utils.RequestUtils.encodeRequestParams(params);
	},

	onCancel: (btn) => {
		const vm = btn.lookupViewModel();
		const modes = BC.utils.BehaviorUtils.modes;
		const ausnahmegenehmigungMode = vm.get('ausnahmegenehmigungMode');
		if (ausnahmegenehmigungMode === modes.view) {
			vm.getView().destroy();
		} else if (ausnahmegenehmigungMode === modes.edit) {
			vm.set('ausnahmegenehmigungMode', modes.view);
			btn.lookupController().readAusnahmegenehmigungData();
		} else if (ausnahmegenehmigungMode === modes.create) {
			vm.getView().destroy();
		}
	},

	onEdit: function (btn) {
		const vm = btn.lookupViewModel();
		const behaviorUtils = BC.utils.BehaviorUtils;
		vm.set('ausnahmegenehmigungMode', behaviorUtils.modes.edit);
		const type = vm.get('currentAusnahmegenehmigungDataType');
		const stichtagmessungInAusnahmebedingungSupported = vm.get('stichtagmessungInAusnahmebedingungSupported');
		if (stichtagmessungInAusnahmebedingungSupported && type === HDSM.EnumMetadata.system.AusnahmegenehmigungType.constants.STICHTAGMESSUNG.name) {
			this.readStichtagmessung(vm.get('idStichtagmessungToInclude'));
		}
		this.setModeBehaviorForBegruendung();
	},

	/**
	 * Change mode behaviors for radioFields
	 * @param checkBox
	 * @param newValue
	 * @param oldValue
	 */
	onCheck: function (checkBox, newValue, oldValue) {
		const vm = this.getViewModel();
		if (newValue) {
			vm.set('gruppeMessungRadioValue', checkBox.getItemId() === 'rfGruppeMessung');
			vm.set('stichtagMessungRadioValue', checkBox.getItemId() === 'rfStichtagmessung');
			this.setModeBehaviorForBegruendung();
		}
	},

	/**
	 * Set to active save button
	 * @param data
	 * @param {string} value
	 */
	// onChangeBegruendungAusnahmegenehmigung: function (data, value) {
	// 	const vm = this.getViewModel();
	// 	const behaviorUtils = BC.utils.BehaviorUtils;
	// 	const type = vm.get('currentAusnahmegenehmigungDataType');
	// 	if (value !== '' && type !== null) {
	// 		if (vm.get('ausnahmegenehmigungMode') !== behaviorUtils.modes.view) {
	// 			this.setBehaviorForSaveButton(behaviorUtils.behaviors.ENABLED);
	// 		}
	// 	} else {
	// 		if (vm.get('ausnahmegenehmigungMode') !== behaviorUtils.modes.view) {
	// 			this.setBehaviorForSaveButton(behaviorUtils.behaviors.DISABLED);
	// 		}
	// 	}
	// },

	/**
	 * @typedef {BC.KeyValueOTO & HDSM.planer.detail.PlanerStichtagmessungOTO} HDSM.planer.detail.PlanerStichtagmessungWithKeyValue
	 */

	/**
	 * create formatted data to zeitraum von/bis store
	 * @param  dataToFormat data to format to store
	 */
	createFormattedDataForZeitraumStore: (dataToFormat) => {
		const formattedData = [];
		dataToFormat.forEach(/** @param {HDSM.planer.detail.PlanerStichtagmessungOTO} item */item => {
			const text = item.zeitraum;
			const itemDate = item.stichtagDatum.slice(0, 10);
			const id = item.idStichtagmessung;
			/** @type {HDSM.planer.detail.PlanerStichtagmessungWithKeyValue} */
			const formattedDate = Object.assign({ id, text: `${text}/${itemDate}` }, item);
			formattedData.push(formattedDate);
		});
		return formattedData;
	},

	/**
	 * Set zeitraumVon, zeitraumBis and zeitraumVonStore, zeitraumBisStore
	 * @param zeitraumVon {HDSM.planer.detail.PlanerStichtagmessungOTO}
	 * @param zeitraumBis {HDSM.planer.detail.PlanerStichtagmessungOTO}
	 * @param zeitraumVonStore
	 * @param zeitraumBisStore
	 */
	setZeitraumsAndStores: function (zeitraumVon, zeitraumBis, zeitraumVonStore, zeitraumBisStore) {
		const vm = this.getViewModel();
		vm.get('zeitraumVonStore').setData(zeitraumVonStore);
		vm.get('zeitraumBisStore').setData(zeitraumBisStore);
		vm.set('zeitraumVon', zeitraumVon);
		vm.set('zeitraumBis', zeitraumBis);
		this.setFilterOnZeitraumBis(zeitraumVon.idStichtagmessung);
	},

	/**
	 * Resets date year if it is out of current year
	 * @param dp
	 * @param date
	 * @returns {*}
	 */
	checkAndResetJahr: function (dp, date) {
		const vm = this.getViewModel();
		const jahr = vm.get('jahr');
		let resetDate = date;
		if (date && (Object.prototype.toString.call(date) === "[object Date]") && date.getFullYear() !== jahr) {
			resetDate.setFullYear(jahr);
			dp.setValue(resetDate);
		}
		return resetDate;
	},

	/**
	 * Change Value for dateField von
	 * @param dp
	 * @param date
	 */
	onChangeDateFieldVon: function (dp, date) {
		const resetDate = this.checkAndResetJahr(dp, date);
		// set dateFieldBis to maximum of its value and dateFieldVon value
		const dateFieldBis = this.lookupReference('dateFieldBis');
		if (resetDate && (Object.prototype.toString.call(resetDate) === "[object Date]") &&
			dateFieldBis.value && dateFieldBis.value < resetDate) {
			dateFieldBis.setValue(resetDate);
		}
	},

	/**
	 * Change Value for dateField bis
	 * @param dp
	 * @param date
	 */
	onChangeDateFieldBis: function (dp, date) {
		const resetDate = this.checkAndResetJahr(dp, date);
		// set dateFieldBis to maximum of its value and dateFieldVon value
		const dateFieldVon = this.lookupReference('dateFieldVon');
		if (resetDate && (Object.prototype.toString.call(resetDate) === "[object Date]") &&
			dateFieldVon.value && dateFieldVon.value > resetDate) {
			dp.setValue(dateFieldVon.value);
		}
	},

	/**
	 * check right zeitraum for zeitraumBis combobox
	 * @param comboBox
	 * @param newValue
	 */
	onCheckZeitraum: function (comboBox, newValue) {
		const zeitraumBisComboBox = this.lookupReference('zeitraumBisComboBox');
		const valueOfZeitraumBis = zeitraumBisComboBox.lastSelection[0] ? zeitraumBisComboBox.lastSelection[0].get('idStichtagmessung') : null;
		if (valueOfZeitraumBis !== null && newValue.get('idStichtagmessung') > valueOfZeitraumBis) {
			zeitraumBisComboBox.setValue(newValue);
		}
		comboBox.lookupController().setFilterOnZeitraumBis(newValue.get('idStichtagmessung'))
	},

	/**
	 * Set filter for zeitraumBisStore
	 * @param value
	 */
	setFilterOnZeitraumBis: function (value) {
		const zeitraumBisStore = this.getViewModel().get('zeitraumBisStore');
		zeitraumBisStore.clearFilter();
		zeitraumBisStore.filter(function (rec) {
			return rec.get('idStichtagmessung') >= value;
		});
	},

	/**
	 * Find zeitraum from stichtagmessung data
	 * @param {HDSM.planer.detail.PlanerStichtagmessungOTO[]} data
	 * @param id
	 */
	findZeitraumFromStichtagmessung: (data, id) => {
		let zeitraum = {};
		data.forEach(item => {
			if (item.idStichtagmessung === id) {
				zeitraum = item;
			}
		});
		return zeitraum;
	},

	/**
	 * Set active detail tab for lw planer detail body
	 * @param detailTab
	 * @param type
	 */
	setActiveDetailTab: function (detailTab, type) {
		const vm = this.getViewModel();
		const slaveTabPanel = detailTab.lookupReference('slaveTabPanel');
		const schedulerData = detailTab.getViewModel().get('schedulerData');
		const modellSet = vm.get('ausnahmegenehmigungData.' +
			HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungOTOModel.metadata.idModellSet.name);
		let index = 0;
		let activeIndex = -1;
		// TODO: jm - check
		schedulerData.forEach(item => {
			if (type === HDSM.EnumMetadata.system.AusnahmegenehmigungType.constants.STICHTAGMESSUNG.name && item.isUebersichtTab) {
				activeIndex = index;
			} else {
				if (item.idModellSet === modellSet) {
					activeIndex = index;
				}
			}
			index++;
		});
		slaveTabPanel.setActiveTab(activeIndex);
	},

	/**
	 * Set behavior for save button
	 * @param behavior
	 */
	setBehaviorForSaveButton: function (behavior) {
		this.getViewModel().set('behaviorSaveAusnahmegenehmigung', behavior);
	},

	/**
	 * Set modeBehavior (readOnlyForViewOnly) for begruendung text area
	 */
	setModeBehaviorForBegruendung: function () {
		this.getViewModel().set('begruendungModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly);
	},

	/**
	 * set mode behavior for stichtagmessung radio field and components
	 * @param stichtagRadioFieldModeBehavior
	 * @param stichtagComponentsModeBehavior
	 */
	setModeBehaviorForStichtags: function (stichtagRadioFieldModeBehavior, stichtagComponentsModeBehavior) {
		const vm = this.getViewModel();
		vm.set('defaultStichtagmessungModeBehavior', stichtagRadioFieldModeBehavior);
		vm.set('defaultStichtagmessungComponentsModeBehavior', stichtagComponentsModeBehavior);
	},

	onAnfrageSelected: function (comboBox, selectRecord) {
		const me = this,
			view = this.getView(),
			vm = this.getViewModel(),
			planerName = me.getViewModel().get('planerName'),
			params = {
				idAnfrage: selectRecord.getId()
			};

		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: `${planerName}/readModelSetCombo.json`,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/**@type {HDSM.planer.detail.PlanerAusnahmegenehmigungStichtagmessungOTO}*/
				const data = result.data;
				if (result.success && data) {
					const gruppeStore = vm.get('gruppeStore');
					gruppeStore.loadRawData(data);
					vm.set('ausnahmegenehmigungData.' + HDSM.modelGen.planer.detail.PlanerAusnahmegenehmigungOTOModel.metadata.idModellSet.name, null);
				}

			})
			.always(view.setLoading.bind(view, false))
			.done();
	}
});