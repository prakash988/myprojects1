/**
 * planer detail body controller
 *
 * @author Ladislav Solana
 * @since 06-Feb-19
 * @abstract
 */

Ext.define('HDSM.view.planer.detail.PlanerDetailBodyController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.hdsmPlanerDetailBodyController',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'BC.utils.RequestUtils',
		'HDSM.i18n',
		'HDSM.modelGen.planer.detail.PlanerDataOTOModel',
		'HDSM.utils.ObjectUtils',
		'HDSM.utils.SchedulerHelper'
	],

	uses: [
		'BC.utils.CommonUtils',
		'BC.utils.BehaviorUtils'
	],

	init: function () {
		const me = this,
			vm = me.getViewModel();

		vm.bind('{jahr}', () => {
			// In case year is changed, switch back to Übersicht
			vm.set('subTabIndex', 0);
		});
	},

	onRefresh: function () {
		const me = this;
		const view = me.getView();
		const vm = me.getViewModel();
		const planerName = me.getViewModel().get('planerName');
		/** @type {HDSM.planer.PlanerRequestITO} params */
		const params = {};
		params.idHaendler = vm.get('idHaendler');  //parent vm
		params.jahr = vm.get('jahr');  //parent vm

		BC.utils.RequestUtils.encodeRequestParams(params);

		view.setLoading(true);
		me.resetData();
		BC.utils.RequestUtils
			.ajax({
				url: `${planerName}/readPlanersData.json`,
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				/** @type {HDSM.planer.detail.PlanerDataOTO} */
				const data = result.data;

				if (result.success && data) {
					if (data.subTabData) {
						const schedulerData = me.transformSchedulerData(data);

						vm.getSchData().setSchedulerData(schedulerData);
						vm.set('schedulerData', schedulerData);
						const gruppeSet = me.transformModelSet(data.subTabData);
						vm.get('gruppeStore').setData(gruppeSet);
						vm.notify();

						me.manageSlaveTabs(schedulerData);
						vm.notify();
						me.changeSchedulerTimeSpan();
					} else {
						/** @type {HDSM.planer.detail.PlanerNoDataOTO} */
						const dataMessage = result.data;
						vm.set('schedulerDataMessage', dataMessage);
					}
					// set permissions on detail tab view model
					vm.set('schedulerDataPermissions', {
						[HDSM.modelGen.planer.detail.PlanerDataOTOModel.metadata.ausnahmegenehmigungCreatePermissionLevel.name]: data.ausnahmegenehmigungCreatePermissionLevel,
						[HDSM.modelGen.planer.detail.PlanerDataOTOModel.metadata.ausnahmegenehmigungModificationPermissionLevel.name]: data.ausnahmegenehmigungModificationPermissionLevel,
						[HDSM.modelGen.planer.detail.PlanerDataOTOModel.metadata.ausnahmegenehmigungViewPermissionLevel.name]: data.ausnahmegenehmigungViewPermissionLevel,
					});
				}
				view.setLoading(false);
			})
			.done();
	},

	/**
	 * event on double click on 'event' in scheduler
	 * @param scheduler
	 * @param eventRecord
	 * @param resourceObject
	 */
	onEventDblClick: function (scheduler, eventRecord, resourceObject) {
		const vm = this.getViewModel() || this.lookupViewModel();
		const ausnahmegenehmigungViewPermissionLevel = vm.get('schedulerDataPermissions.' +
			HDSM.modelGen.planer.detail.PlanerDataOTOModel.metadata.ausnahmegenehmigungViewPermissionLevel.name);
		if (eventRecord.data.idAusnahmegenehmigung && ausnahmegenehmigungViewPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			const idAusnahmegenehmigung = eventRecord.data.idAusnahmegenehmigung;
			const mode = BC.utils.BehaviorUtils.modes.view;
			const vm = scheduler.up('hdsmPlanerDetailTab').getViewModel();
			vm.set('idAusnahmegenehmigung', idAusnahmegenehmigung);
			const view = vm.getView();
			vm.set('ausnahmegenehmigungMode', mode);
			view.getPlanerAusnahmegenehmigungDialog().show();
		}
	},

	onRowDblClick: function (row, record, element, rowIndex) {
		const vm = this.getViewModel();
		if (vm.get('subTabIndex') === 0) { // We need this only on Übersicht subtab
			// vm.set('subTabIndex', rowIndex + 1); // this works the same as line below, but there is a problem with layout after rowdblclick on Übersicht

			const ld = vm.linkData;
			if (ld.jahr == 2022 && ld.planerName=='fbcVfwPlaner')
			{
				rowIndex = rowIndex - 1;
			}

			this.lookupReference('slaveTabPanel').setActiveTab(rowIndex + 1);
			// Row index corresponds with subtab index, but we need to increase it by 1 to skip Übersicht subtab
		}
	},

	resetData() {
		const vm = this.getViewModel();
		vm.set('schedulerData', null);
		vm.set('schedulerDataMessage', null);
	},

	/**
	 * Changes scheduler time span (startDate, endDate) with regards to the selected jahr.
	 */
	changeSchedulerTimeSpan() {
		const me = this;
		const view = me.getView();
		const vm = me.getViewModel();
		if (view) {
			const grid = me.lookupReference('PlanerSchedulerGrid');
			const grid2 = me.lookupReference('PlanerSchedulerGrid2');
			const today = new Date();
			const startDate = new Date(vm.get('jahr') || today.getFullYear(), 0, 1, 0, 0);
			const endDate = new Date(vm.get('jahr') || today.getFullYear(), 11, 31, 23, 59, 59);
			grid.setTimeSpan(startDate, endDate);
			grid2.setTimeSpan(startDate, endDate);
		}
	},

	/**
	 * @typedef {HDSM.planer.detail.PlanerSubTabDataOTO} HDSM.planer.detail.TransformedUebersichtSubTab
	 * @property {Boolean} hasMindAnzahlColumn
	 * @property {Boolean} isUebersichtTab
	 */

	/**
	 * @param {HDSM.planer.detail.PlanerSubTabDataOTO[]} modellGruppeSubTabs
	 * @param {HDSM.planer.detail.PlanerUebersichtResourceOTO[]} uebersichtResources
	 */
	transformModellGruppeSubTabs(modellGruppeSubTabs, uebersichtResources) {
		modellGruppeSubTabs.forEach(subTab => {
			if (subTab.groups && subTab.groups.length > 0) {
				// add richtlinie (copy from uebersicht resource) as first resource
				const firstGroup = subTab.groups[0];
				// we need deep clone of resource object
				const richtlinieResource =
					HDSM.utils.ObjectUtils.cloneDeep(uebersichtResources.find(resource => resource.idModellSet === subTab.idModellSet));
				const transformedRichtlinieResource = Object.assign({ isRichtlinie: true }, richtlinieResource);
				firstGroup.resources.unshift(transformedRichtlinieResource);
			}
		});
		return modellGruppeSubTabs;
	},

	/**
	 * @param {HDSM.planer.detail.PlanerSubTabDataOTO} uebersichtSubTab
	 */
	transformUebersichtSubTab(uebersichtSubTab) {
		const vm = this.getViewModel();
		const stichtagmessungSupported = vm.get('stichtagmessungSupported');
		/** @type {HDSM.planer.detail.TransformedUebersichtSubTab} */
		let transformedUebersichtSubTab = Object.assign(
			{ hasMindAnzahlColumn: true, isUebersichtTab: true },
			uebersichtSubTab
		);
		if (transformedUebersichtSubTab.groups && transformedUebersichtSubTab.groups.length > 0) {
			/** @type HDSM.planer.detail.PlanerUebersichtGroupDataOTO */
			const firstGroup = transformedUebersichtSubTab.groups[0];
			const transformedStichtagsmessung = Object.assign({ isStichtagsmessung: true }, firstGroup.stichtagsmessung);
			const transformedAktuelleMessungGesamt = Object.assign({ isAktuelleMessungGesamt: true }, firstGroup.aktuelleMessungGesamt);
			stichtagmessungSupported ?
				firstGroup.resources.unshift(transformedStichtagsmessung, transformedAktuelleMessungGesamt) :
				firstGroup.resources.unshift(transformedAktuelleMessungGesamt);
		}
		return transformedUebersichtSubTab;
	},

	/**
	 *  @param {HDSM.planer.detail.PlanerDataOTO} schedulerData
	 */
	transformSchedulerData(schedulerData) {
		const uebersichtResources =
			schedulerData.uebersichtSubTabData && schedulerData.uebersichtSubTabData.groups &&
			schedulerData.uebersichtSubTabData.groups[0] ?
				schedulerData.uebersichtSubTabData.groups[0].resources :
				[];
		// transform uebersicht sub tab
		const transformedUebersichtSubTab = this.transformUebersichtSubTab(schedulerData.uebersichtSubTabData);
		// transform modell gruppe sub tab
		const transformedSubTabs = this.transformModellGruppeSubTabs(schedulerData.subTabData, uebersichtResources);
		// concat uebersichtSubTab with rest of tabs
		return [].concat(transformedUebersichtSubTab, transformedSubTabs);
	},

	/**
	 * @param {HDSM.planer.detail.PlanerSubTabDataOTO[]} schedulerData
	 */
	manageSlaveTabs: function (schedulerData) {
		const me = this;
		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
			const slaveTabPanel = me.lookupReference('slaveTabPanel');
			slaveTabPanel.removeAll(true, false);
			for (let i = 0; i < schedulerData.length; i++) {
				const subTab = {};
				subTab.title = schedulerData[i].name;
				subTab.dataIndex = i;
				if (schedulerData[i].hasMindAnzahlColumn) {
					subTab.hasMindAnzahlColumn = schedulerData[i].hasMindAnzahlColumn;
				}
				if (schedulerData[i].isUebersichtTab) {
					subTab.isUebersichtTab = schedulerData[i].isUebersichtTab;
				}
				slaveTabPanel.add(subTab);
			}
			slaveTabPanel.setActiveTab(me.getViewModel().get('subTabIndex') || 0);
			me.loadDataForLinesPluginStore(schedulerData);
		});
	},

	transformTimeLines: function (timeLines) {
		const transformTimeLines = [];
		timeLines.forEach(item => {
			transformTimeLines.push({
				Date: Ext.Date.parse(item.date, BC.utils.ComponentConstants.dateFormat.server) || new Date(item.date),
				Text: ''
			})
		});

		return transformTimeLines;
	},


	/**
	 * @param {HDSM.planer.detail.PlanerSubTabDataOTO[]} schedulerData
	 */
	loadDataForLinesPluginStore: function (schedulerData) {
		const vm = this.getViewModel();
		const grid = this.lookupReference('PlanerSchedulerGrid');
		const grid2 = this.lookupReference('PlanerSchedulerGrid2');
		const plugin = grid.findPlugin('scheduler_lines');
		const plugin2 = grid2.findPlugin('scheduler_lines');
		const store = plugin.config.store;
		const store2 = plugin2.config.store;
		/**
		 * @type {HDSM.planer.detail.PlanerSubTabDataOTO}
		 */
		const uebersichtSubTabData = schedulerData[0];
		vm.set('timeLines', uebersichtSubTabData.timeLines);

		const transformTimeLines = this.transformTimeLines(uebersichtSubTabData.timeLines);
		store.loadData(transformTimeLines);
		store2.loadData(transformTimeLines);
	},

	/**
	 * @param {Ext.tab.Panel} tabPanel
	 * @param {Ext.Component} newCard
	 */
	onSlaveTabChange: function (tabPanel, newCard) {
		const me = this;
		const vm = me.getViewModel();
		const dataIndex = (newCard) ? newCard.dataIndex : -1;

		const resources = vm.getSchData().getResourceRecords(dataIndex);
		const events = vm.getSchData().getEventRecords(dataIndex);

		vm.set('subTabIndex', dataIndex);
		vm.notify();

		if (vm.get('jahr') === 2019 && dataIndex === 0) { // Übersicht subtab of the year 2019 (There is Stichtagsmessung (bonusrelevant) resource)
			me.getStore('schedulerResourceStore').loadData(resources.slice(0, 2));
			me.getStore('schedulerEventStore').loadData(events); // Maybe events should be also filtered
			me.getStore('schedulerResourceStore2').loadData(resources.slice(2));
			me.getStore('schedulerEventStore2').loadData(events);
		} else {
			me.getStore('schedulerResourceStore').loadData(resources.slice(0, 1));
			me.getStore('schedulerEventStore').loadData(events);
			me.getStore('schedulerResourceStore2').loadData(resources.slice(1));
			me.getStore('schedulerEventStore2').loadData(events);
		}

		this.switchGridColumns(newCard);
		this.switchGridColumns2(newCard);
	},

	switchGridColumns(newTab) {
		/* HPTASK juraj.mosko 18.02.2019 17:43 refactor after presentation
		  * https://examples.sencha.com/extjs/6.6.0/examples/kitchensink/#actions-grid
		  * https://examples.sencha.com/extjs/6.6.0/examples/kitchensink/#reconfigure-grid
		 */
		const vm = this.getViewModel();
		const grid = this.lookupReference('PlanerSchedulerGrid');
		const gridColumns = grid.getColumns();

		// TODO: is column 0 the right column?
		// change renderer of first column
		const column0 = gridColumns[0];
		if (newTab.isUebersichtTab) {
			column0.renderer = this.uebersichtRenderer;
			column0.setText(HDSM.i18n.text.lw.field.label.MODEL);
		} else {
			column0.renderer = this.modelGruppeRenderer.bind(this);
			column0.setText(HDSM.i18n.text.text.lw.field.label.FAHRZEUGE);
		}

		// TODO: is column 1 the right column?
		// toggle Anzahl columns
		const column1 = gridColumns[1];
		const column2 = gridColumns[2];
		const column1WidthMind = vm.get('anzahlColumnWidthMind');
		const column1WidthDate = vm.get('anzahlColumnWidthDate');
		const alreadyRendered = vm.get('alreadyRendered');
		if (newTab.hasMindAnzahlColumn) {
			if (alreadyRendered) {
				// not rendered for the first time (it is switch from subtab where anzahl columns are not visible), change column widths
				if (column1.isHidden()) {
					column0.setWidth(column0.getWidth() - (column1WidthMind + column1WidthDate));
				}
			} else {
				// rendered for the first time, remember it
				vm.set('alreadyRendered', true);
			}
			column1.show();
			column2.show();

		} else {
			if (!column1.isHidden()) {
				column0.setWidth(column0.getWidth() + (column1WidthMind + column1WidthDate));
			}
			column1.hide();
			column2.hide();
		}
	},

	switchGridColumns2(newTab) {
		/* HPTASK juraj.mosko 18.02.2019 17:43 refactor after presentation
		  * https://examples.sencha.com/extjs/6.6.0/examples/kitchensink/#actions-grid
		  * https://examples.sencha.com/extjs/6.6.0/examples/kitchensink/#reconfigure-grid
		 */
		const vm = this.getViewModel();
		const grid = this.lookupReference('PlanerSchedulerGrid2');
		const gridColumns = grid.getColumns();

		// TODO: is column 0 the right column?
		// change renderer of first column
		const column0 = gridColumns[0];
		if (newTab.isUebersichtTab) {
			column0.renderer = this.uebersichtRenderer;
			column0.setText(HDSM.i18n.text.lw.field.label.MODEL);
		} else {
			column0.renderer = this.modelGruppeRenderer.bind(this);
			column0.setText(HDSM.i18n.text.text.lw.field.label.FAHRZEUGE);
		}

		// TODO: is column 1 the right column?
		// toggle Anzahl columns
		const column1 = gridColumns[1];
		const column2 = gridColumns[2];
		const column1WidthMind = vm.get('anzahlColumnWidthMind');
		const column1WidthDate = vm.get('anzahlColumnWidthDate');
		const alreadyRendered = vm.get('alreadyRendered2');
		if (newTab.hasMindAnzahlColumn) {
			if (alreadyRendered) {
				// not rendered for the first time (it is switch from subtab where anzahl columns are not visible), change column widths
				if (column1.isHidden()) {
					column0.setWidth(column0.getWidth() - (column1WidthMind + column1WidthDate));
				}
			} else {
				// rendered for the first time, remember it
				vm.set('alreadyRendered2', true);
			}
			column1.show();
			column2.show();

		} else {
			if (!column1.isHidden()) {
				column0.setWidth(column0.getWidth() + (column1WidthMind + column1WidthDate));
			}
			column1.hide();
			column2.hide();
		}
	},
	mindAnzahlRenderer(value, metaData, record, rowIndex, colIndex, store) {
		const data = record.data;
		return data.minAnzahlUnterschiedlicherModelle ? `${data.mindAnzahl} (${data.minAnzahlUnterschiedlicherModelle})` : data.mindAnzahl;
	},

	aktuelleAnzahlRenderer(value, metaData, record, rowIndex, colIndex, store) {
		const data = record.data;
		return data.aktuelleAnzahlUnterschiedlicherModelle ?
			`${data.aktuelleAnzahl} (${data.aktuelleAnzahlUnterschiedlicherModelle})` : data.aktuelleAnzahl;
	},

	uebersichtRenderer(value, metaData, record, rowIndex, colIndex, store) {
		/** @type {HDSM.planer.detail.PlanerUebersichtResourceOTO} */
		const { data } = record;
		const vm = this.getViewModel() || this.lookupViewModel();
		let result;
		if (data.isStichtagsmessung) {
			result = value;
		} else if (data.isAktuelleMessungGesamt) {
			result = value;
		} else if (data.level > 0) {
			// indent data
			const indentLevelSize = data.level * 10;
			const labelPrefix = vm ? vm.get('indentedModelGruppeLabelPrefix') : null;
			result = `<span style="padding-left:${indentLevelSize}px">${labelPrefix ? labelPrefix + ' ' : ''}${value}</span>`;
		} else {
			result = value;
		}
		return result;
	},

	modelGruppeRenderer(value, metaData, record, rowIndex, colIndex, store) {
		/** @type {HDSM.planer.detail.PlanerModelGrpResourceOTO} */
		const { data } = record;
		const vm = this.getViewModel() || this.lookupViewModel();
		const year = vm.get('dateAnzahlText');
		let result;
		if (data.isRichtlinie) {
			const richtlinieLabelPrefix = vm ? vm.get('richtlinieLabelPrefix') : '';
			const aktuelleAnzahlUnterschiedlicherModelle = data.aktuelleAnzahlUnterschiedlicherModelle ?
				` (${data.aktuelleAnzahlUnterschiedlicherModelle} ${HDSM.i18n.text.MODELLE})` : '';
			const minAnzahlUnterschiedlicherModelle = data.minAnzahlUnterschiedlicherModelle ?
				` (${data.minAnzahlUnterschiedlicherModelle} ${HDSM.i18n.text.MODELLE})` : '';
			const newLine = aktuelleAnzahlUnterschiedlicherModelle !== '' && minAnzahlUnterschiedlicherModelle !== '' ? `<br />` : '';
			result = `${richtlinieLabelPrefix} ${data.mindAnzahl} ${HDSM.i18n.text.STK_}${minAnzahlUnterschiedlicherModelle}, ${newLine} ${data.aktuelleAnzahl} ${HDSM.i18n.text.STK_} ${aktuelleAnzahlUnterschiedlicherModelle} ${HDSM.i18n.text.ZUM} ${year}`;
		} else if (data.idAusnahmegenehmigung) {
			// ausnahmegenehmigung
			result = `${HDSM.i18n.text.lwplaner.ausnahmegenehmigung.label.AUSNAHMEGENEHMIGUNG} ${data.idAusnahmegenehmigung}<br />${HDSM.i18n.text.lwplaner.ausnahmegenehmigung.change.part1.ERFASST_VON} ${data.benutzerName} ${HDSM.i18n.text.lwplaner.ausnahmegenehmigung.change.part2.AM} ${BC.utils.DateUtils.formatDate(data.date, HDSM.utils.SchedulerHelper.displayDateFormat)}`;
		} else if (data.idBestellung) {
			const isHdlGruppeHidden = vm ? vm.get('isHdlGruppeHidden') : false;
			const dataValue = `${data.fgn ? data.fgn + ' / ' : ''}${data.bestellungNummer}${data.haendlerNummer && !isHdlGruppeHidden ? ' / ' + data.haendlerNummer : ''}`;
			const meineFzgRight = BC.Benutzer.rights.BCnMeineFahrzeugeRecht;

			// model group bestellung
			if (meineFzgRight && meineFzgRight.BROWSE.permissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
				result = `<span title="${data.modellBezeichnung}">${data.modellBezeichnung}</span><br />` + BC.utils.LinkUtils.generateLink(
					'(' + dataValue + ')',
					this.openTabFromMeineFzgLink(data.bestellungNummer)
				);
			} else {
				result = `<span title="${data.modellBezeichnung}">${data.modellBezeichnung}</span><br />` + '(' + dataValue + ')'
			}
		} else {
			// empty resource
			result = value;
		}
		return result;
	},

	/**
	 *
	 * @param subData {HDSM.planer.detail.PlanerSubTabDataOTO[]}
	 * @returns {BC.KeyValueOTO[]}
	 */
	transformModelSet(subData) {
		/** @type BC.KeyValueOTO[] */
		const modelSet = [];
		subData.forEach(item => {
			modelSet.push({ text: item.name, id: item.idModellSet });
		});
		return modelSet;
	},

	/**
	 *
	 * @param value
	 */
	openTabFromMeineFzgLink: function (value) {
		return this.openBrowse(true, value);
	},

	openBrowse: function (withParams, value = null) {
		const me = this;

		// browse tab
		const xtypeBrowse = me.getView().getMeineFzgBrowseTabConfig().xtype;
		return function () {
			HDSM.view.main.MainTabPanel.openTab(
				withParams ?
					me.createTabConfig(xtypeBrowse, value) :
					{
						xtype: xtypeBrowse,
						isSingleInstance: true
					}
			);
		}
	},

	/**
	 * create tab config, return object
	 * @param xtype
	 * @param value
	 */
	createTabConfig: function (xtype, value = null) {

		let defaultTabConfig = {
			xtype: xtype
		};

		if (value) {
			return Object.assign({
				viewModel: {
					data: {
						filteringEntity: null,
						filterValue: value,
						gridConfigCode: 'CAR_LINK_BESTELLNUMMER'
					}
				}
			}, defaultTabConfig);
		} else {
			return defaultTabConfig;
		}
	},
});
