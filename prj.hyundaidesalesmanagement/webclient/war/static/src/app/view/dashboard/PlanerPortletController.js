/**
 * Lw Planer Portlet controller
 *
 * @author Vladislav Kostka
 * @since 05-02-2019
 */
Ext.define('HDSM.view.dashboard.PlanerPortletController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.hdsmPlanerPortletController',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.RequestUtils',
		'HDSM.i18n',
		'HDSM.modelGen.planer.PlanerPortletModellSetDetailOTOModel'
	],

	onRefresh: function () {
		const vm = this.getViewModel();
		const selectedIdHaendler = vm.get('selectedIdHaendler');
		if (selectedIdHaendler) {
			// haendler is selected by combo box, refresh his data
			this.loadPortletData(selectedIdHaendler);
		} else {
			// haendler is not selected by combo box or combo box is not visible, refresh basic info
			this.onLoadBasicInfoPortlet();
		}
	},

	onLoadBasicInfoPortlet: function () {
		const me = this;
		const view = this.getView();
		const vm = this.getViewModel();

		const planerName = vm.get('planerName');
		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: `${planerName}/readPortletBasicInfo.json`,
				tContext: vm.get('tContext'),
				params: null
			})
			.then(function (result) {
				/**
				 * @type {HDSM.planer.PortletBasicInfoOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					if (data.searchHaendlerPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
						me.getViewModel().set('haendlerComboBoxBehavior', BC.utils.BehaviorUtils.behaviors.ENABLED);
					} else {
						if (BC.Benutzer.idHaendler) {
							me.loadPortletData(BC.Benutzer.idHaendler);
						}
					}
					vm.set('calculationDate', data.calculationDate);
					const planerRight = vm.get('benutzerPlanerRecht');
					const accessPermissionLevel = planerRight.ACCESS.permissionLevel;
					if (accessPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
						vm.set('haendlerDetailsBehavior', BC.utils.BehaviorUtils.behaviors.ENABLED);
						me.createLinkPortlet(BC.Benutzer.idHaendler);
					}
				}
				view.setLoading(false);
			})
			.done();
	},

	loadPortletData: function (idHaendler) {
		const me = this;
		const vm = this.getViewModel();
		const v = this.getView();
		/** @type {HDSM.planer.PortletRequestITO} */
		const params = {};
		if (idHaendler) {
			params.idHaendler = idHaendler;
			const planerName = vm.get('planerName');
			const portletDataArea = me.lookupReference('portletDataArea');
			portletDataArea.setLoading(true);
			vm.get('modelSetStore').removeAll();
			vm.notify();
			BC.utils.RequestUtils
				.ajax({
					url: `${planerName}/readPortletData.json`,
					tContext: vm.get('tContext'),
					params: params
				})
				.then(function (result) {
					me.resetData();
					if (result.success && result.data) {
						/** @type {HDSM.planer.PortletDataOTO} */
						const data = result.data;
						if (data.insteadOfResourcesMessage) {
							vm.set('zuDenDetailsBehavior', BC.utils.BehaviorUtils.behaviors.ENABLED);
							vm.set('portletDataMessageBehavior', BC.utils.BehaviorUtils.behaviors.ENABLED);
							vm.notify();
							vm.set('portletDataMessage', data.insteadOfResourcesMessage);
							if (idHaendler !== null) {
								me.createLinkPortlet(idHaendler);
							}
						} else if (data.resources) {
							vm.set('zuDenDetailsBehavior', BC.utils.BehaviorUtils.behaviors.ENABLED);
							vm.set('portletDataBehavior', BC.utils.BehaviorUtils.behaviors.ENABLED);
							vm.notify();
							let i
							// Adding value to count, to be able show warning message in graph
							// if empty no message would be rendered at all
							for(i = 0; i < data.resources.length; i++) {
								if( data.resources[i].shortWarningMessageAboutCarsToBeReplaced !== null && data.resources[i].count === null) {
									data.resources[i].count = '';
								}
							}
							vm.set('portletData', data);
							vm.get('modelSetStore').loadData(data.resources);
							if (idHaendler !== null) {
								me.createLinkPortlet(idHaendler);
							}
						} else {
							/** @type {BC.MessageOTO} */
							const dataMessage = result.data;
							vm.set('portletDataMessageBehavior', BC.utils.BehaviorUtils.behaviors.ENABLED);
							vm.notify();
							vm.set('portletDataMessage', dataMessage.text);
						}

					}
					portletDataArea.setLoading(false);
				})
				.done();
		}
	},

	onSelectRecord: function (comboBox, selectRecord) {
		const vm = this.getViewModel();
		const currentSelectedIdHaendler = vm.get('selectedIdHaendler');
		const selectedIdHaendler = selectRecord.getData().idHaendler;
		if (selectedIdHaendler !== currentSelectedIdHaendler) {
			vm.set('selectedIdHaendler', selectedIdHaendler);
			this.loadPortletData(selectedIdHaendler);
		}
	},

	onButtonClick: function (btn) {
		const vm = this.getViewModel();
		const cPermissionLevel = BC.EnumMetadata.permissionLevel.constants;
		const permissionEnabled = cPermissionLevel.ENABLED.name;
		const idHaendler = BC.Benutzer.idHaendler;
		let planerRight = vm.get('benutzerPlanerRecht');
		if (planerRight) {
			if (planerRight.BROWSE.permissionLevel === permissionEnabled && idHaendler === null) {
				// browse tab
				const xtypeBrowse = this.getView().getPlanerBrowseTabConfig().xtype;
				HDSM.view.main.MainTabPanel.openTab(this.createTabConfig(xtypeBrowse))
			} else {
				if (planerRight.ACCESS.permissionLevel === permissionEnabled && idHaendler !== null) {
					// detail tab
					const xtypeDetail = this.getView().getPlanerDetailTabConfig().xtype;
					HDSM.view.main.MainTabPanel.openTab(this.createTabConfig(xtypeDetail, idHaendler))
				}
			}
		}
	},

	resetData() {
		const vm = this.getViewModel();
		vm.set('zuDenDetailsBehavior', BC.utils.BehaviorUtils.behaviors.HIDDEN);
		vm.set('portletDataBehavior', BC.utils.BehaviorUtils.behaviors.HIDDEN);
		vm.set('portletDataMessageBehavior', BC.utils.BehaviorUtils.behaviors.HIDDEN);
	},

	openTabFromLink: function (idHaendler) {
		const me = this;
		const vm = this.getViewModel();
		const cPermissionLevel = BC.EnumMetadata.permissionLevel.constants;
		const permissionEnabled = cPermissionLevel.ENABLED.name;
		let tab;
		let planerRight = vm.get('benutzerPlanerRecht');
		if (planerRight) {
			if (planerRight.BROWSE.permissionLevel === permissionEnabled && idHaendler === null) {
				// browse tab
				const xtypeBrowse = this.getView().getPlanerBrowseTabConfig().xtype;
				tab = function () {
					HDSM.view.main.MainTabPanel.openTab(me.createTabConfig(xtypeBrowse));
				}
			} else {
				if (planerRight.ACCESS.permissionLevel === permissionEnabled && idHaendler !== null) {
					// detail tab
					const xtypeDetail = this.getView().getPlanerDetailTabConfig().xtype;
					tab = function () {
						HDSM.view.main.MainTabPanel.openTab(me.createTabConfig(xtypeDetail, idHaendler))
					};
				}
			}
		}
		return tab;
	},

	/**
	 * create tab config, return object
	 * @param xtype
	 * @param idHaendler
	 */
	createTabConfig: function (xtype, idHaendler = null) {
		const vm = this.getViewModel();
		const planerType = vm.get('planerType');
		let mergedTabConfig = {};
		let defaultTabConfig = {
			xtype: xtype,
			planerType: planerType,
			// if idHaendler is passed, then preselectedJahr is send to the view
			preselectedJahr: idHaendler ? new Date().getFullYear() : null
		};
		// if idHaendler is passed, then idHaendler is send to viewModel for tab
		if (idHaendler) {
			mergedTabConfig = Object.assign({
				viewModel: {
					data: {
						idHaendler: idHaendler
					}
				}
			}, defaultTabConfig);
		} else {
			mergedTabConfig = defaultTabConfig;
		}
		return mergedTabConfig;
	},

	/**
	 * Create link for portlet
	 * @param idHaendler
	 */
	createLinkPortlet: function (idHaendler) {
		const field = this.lookupReference('zuDenDetails');
		field.setHtml(BC.utils.LinkUtils.generateLink(HDSM.i18n.text.ZU_DEN_DETAILS,
			this.openTabFromLink(idHaendler)
		));
	},

	onChartRender: function (chart) {
		const vm = this.getViewModel();
		vm.bind('{chartMaximumMinimum}', function (maxMin) {
			// it also fixes issue with wrong chart redraw (tick labels on wrong place)
			if (chart.getAxes()[0].getMaximum !== maxMin.maximum) {
				chart.getAxes()[0].setMaximum(maxMin.maximum || NaN);
				chart.redraw();
			}
			if (chart.getAxes()[0].getMinimum !== maxMin.minimum) {
				chart.getAxes()[0].setMinimum(maxMin.minimum || NaN);
				chart.redraw();
			}
		});
	},

	onModelSetDataChanged: function () {
		const v = this.getView();
		const chart = v.lookupReference('portletChart');
		if (chart) {
			chart.redraw();

		}
	},

	onCategoryRender: function (cmp, value) {
		let id = cmp.getChart().id + '-' + cmp.id,
			canvas = document.getElementById(id).querySelector('canvas'),
			record = this.getViewModel().getStore('modelSetStore').findRecord(
				HDSM.modelGen.planer.PlanerPortletModellSetDetailOTOModel.metadata.modellSetName.name, value, 0, false, false, true),
			tooltip = '',
			/** @type HDSM.planer.PlanerPortletModellSetDetailOTO */
			data = record && record.getData();

		document.getElementById(id).style.cssText += ';z-index: 50 !important;';

		if (cmp.renderIcons) {
			if (data && data.carsToBeReplacedList.length > 0) {
				value = String.fromCharCode(0xF12A);
			}
			else {
				value = '';
			}
		} else {
			value += '  ';
		}

		if (data && data.carsToBeReplacedList.length > 0) {

			for (let i = 0; i < data.carsToBeReplacedList.length; i++) {
				tooltip += data.carsToBeReplacedList[i].warningMessage + '</br>';
			}
		}

		return {
			value: value,
			canvas: canvas,
			tooltip: tooltip
		}
	}
});
