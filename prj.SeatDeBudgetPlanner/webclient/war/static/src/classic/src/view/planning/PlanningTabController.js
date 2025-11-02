/**
 * Planning Potenzialbasierte TabController
 *
 * @author marek.svoboda
 * @since 13.09.2021
 */
Ext.define('SDBP.view.planning.PlanningTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpPlanningTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'SDBP.EnumMetadata',
		'SDBP.modelGen.planning.common.ChangedForecastPlanningInstrumentInputITOModel',
		'SDBP.modelGen.planning.common.ChangedMonthlyPlanningInstrumentInputITOModel',
		'SDBP.modelGen.planning.common.ForecastPlanningInstrumentInputItemOTOModel',
		'SDBP.modelGen.planning.common.ForecastPlanningInstrumentItemOTOModel',
		'SDBP.modelGen.planning.common.MonthlyPlanningInstrumentInputItemOTOModel',
		'SDBP.modelGen.planning.common.MonthlyPlanningInstrumentItemOTOModel',
		'SDBP.modelGen.planning.common.PlanningInstrumentItemOTOModel',
		'SDBP.modelGen.planning.common.PlanningTreeItemOTOModel',
		'SDBP.modelGen.planning.common.PlanningYearItemOTOModel',
		'SDBP.modelGen.planning.volume.forecast.NewVolumeForecastPlanITOModel',
		'SDBP.modelGen.planning.volume.potential.NewPotentialVolumePlanITOModel'
	],

	uses: [
		'BC.i18n',
		'SDBP.i18n',
		'SDBP.modelGen.planning.common.FavouritePlanningSheetItemOTOModel',
		'SDBP.modelGen.planning.common.PlanningSheetItemOTOModel'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading(true);

		let params = {
			planningTreeConfigurationId: vm.get('planningTreeConfigurationId'),
		}

		BC.utils.RequestUtils
			.ajax({
				url: 'planning/readPlanningDataOTO.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {SDBP.planning.common.PlanningDataOTO} data */
				const data = result.data;

				if (result.success && data) {
					vm.getStore('treepanelStore').setRoot({ expanded: true, children: data.planningYearList });
					vm.set('planningYearCreationPermissionLevel', data.planningYearCreationPermissionLevel);
					vm.set('planningTreeConfigurationId', data.planningTreeConfigurationId);
					vm.getStore('publishedPlanningStore').loadRawData(data.publishedPlanningSheetItemList);
					vm.getStore('favouritesStore').loadRawData(data.favouritePlanningSheetItemList);
					vm.getStore('historyStore').loadRawData(data.planningSheetVisitHistoryList);

				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.Component} component
	 */
	onRender: function () {
		this.onRefresh();
	},

	onItemExpand: function (node, successCallback) {
		if (node.id !== 'root') {
			const me = this,
				v = me.getView(),
				vm = me.getViewModel(),
				/** @type {SDBP.planning.common.PlanningYearItemOTO} data */
				nodeData = node.getData();

			if (vm.get('newYearAppended')) {
				vm.set('newYearAppended', false);
				return;
			}

			let params = {
				planningTreeConfigurationId: vm.get('planningTreeConfigurationId'),
				parentItemId: nodeData.itemId,
				parentItemType: nodeData.planingItemType
			}

			node.removeAll();
			const dummyNode = node.appendChild({
				children: null,
				expanded: false,
				itemId: -1,
				leaf: true,
				name: "Loading...",
				planingItemType: null,
				year: null
			});

			v.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'planning/readPlanningItems.json',
					tContext: vm.get('tContext'),
					params: BC.utils.RequestUtils.encodeRequestParams(params)
				})
				.then(function (result) {
					/** @type {SDBP.planning.common.PlanningDataOTO[]} data */
					const data = result.data;

					if (result.success && data) {
						node.appendChild(data);
						node.removeChild(dummyNode);

						if (Ext.isFunction(successCallback)) {
							successCallback();
						}
					}
				}).always(v.setLoading.bind(v, false))
				.done();
		}
	},

	onItemCollapse: function (node) {
		if (node.id !== 'root') {
			const me = this,
				v = me.getView(),
				vm = me.getViewModel(),
				/** @type {SDBP.planning.common.PlanningYearItemOTO} data */
				nodeData = node.getData();

			let params = {
				planningTreeConfigurationId: vm.get('planningTreeConfigurationId'),
				parentItemId: nodeData.itemId,
				parentItemType: nodeData.planingItemType
			}

			v.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'planning/collapsePlanningItem.json',
					tContext: vm.get('tContext'),
					params: BC.utils.RequestUtils.encodeRequestParams(params)
				})
				.then(function (result) {
					if (result.success) {
					}
				}).always(v.setLoading.bind(v, false))
				.done();
		}
	},

	onNewYearClick: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading(true);

		let params = {
			planningTreeConfigurationId: vm.get('planningTreeConfigurationId')
		}


		BC.utils.RequestUtils
			.ajax({
				url: 'planning/createNextPlanningYear.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type {SDBP.planning.common.PlanningYearItemOTO} data */
				const data = result.data;

				if (result.success && data) {
					vm.set('newYearAppended', true);
					vm.getStore('treepanelStore').getRoot().insertChild(0, data);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onOpenCreateDialog: function () {
		this.getViewModel().set('inputName', '');
		this.openDialog(BC.utils.BehaviorUtils.modes.create);
	},

	onOpenEditDialog: function () {
		this.openDialog(BC.utils.BehaviorUtils.modes.edit);
	},

	openDialog: function (mode) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		vm.set('dialogMode', mode);
		vm.notify();

		v.getPlanningInstrumentDialog().show();
	},

	onCloseDialog: function () {
		this.getView().getPlanningInstrumentDialog().hide();
	},

	onOpenCreatePlanDialog: function () {
		const me = this,
			vm = me.getViewModel();
		const planingItemType = vm.get('selectedTreeRecord').get(SDBP.modelGen.planning.common.PlanningInstrumentItemOTOModel.metadata.planingItemType.name);
		switch (planingItemType) {
			case SDBP.EnumMetadata.planning.PlanningItemType.constants.MONTHLY_PLANNING_INSTRUMENT_INPUT.name:
				me.onOpenCreatePotentialVolumePlanDialog();
				break;
			case SDBP.EnumMetadata.planning.PlanningItemType.constants.FORECAST_PLANNING_INSTRUMENT_INPUT.name:
				me.onOpenCreateForecastPlanDialog();
				break;
		}
	},

	onOpenCreateForecastPlanDialog: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = {
				aValue: vm.get('contextMenuNodeId')
			}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'planning/getNewVolumeForecastPlan.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type {SDBP.planning.volume.forecast.NewVolumeForecastPlanOTO} data */
				const data = result.data;

				if (result.success && data) {
					vm.set('dataSourceType', data.dataSourceType);
					vm.set('forecastVolumePlanCreationData', data);

					v.getForecastVolumePlanCreationDialog().show();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onOpenCreatePotentialVolumePlanDialog: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = {
				aValue: vm.get('contextMenuNodeId')
			}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'planning/getNewPotentialVolumePlan.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type {SDBP.planning.volume.potential.NewPotentialVolumePlanOTO} data */
				const data = result.data;

				if (result.success && data) {
					vm.set('dataSourceType', data.dataSourceType);
					vm.set('potentialVolumePlanCreationData', data);

					v.getPotentialVolumePlanCreationDialog().show();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onClosePotentialVolumePlanCreationDialog: function () {
		this.getView().getPotentialVolumePlanCreationDialog().hide();
	},

	onCloseForecastVolumePlanCreationDialog: function () {
		this.getView().getForecastVolumePlanCreationDialog().hide();
	},

	onCloseForecastVolumePlanDetailDialog: function () {
		this.getView().getForecastVolumePlanDetailDialog().hide();
	},

	onPotentialVolumePlanCreationSave: function () {
		const me = this,
			v = this.getView(),
			vm = me.getViewModel(),
			/** @type {SDBP.planning.volume.potential.NewPotentialVolumePlanOTO} data */
			data = vm.get('potentialVolumePlanCreationData'),
			parentNodeId = data.planningInstrumentInputId,
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('potentialVolumePlanCreationData'), SDBP.modelGen.planning.volume.potential.NewPotentialVolumePlanITOModel.metadata);

		v.setLoading(true);
		v.getPotentialVolumePlanCreationDialog().setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'planning/createPotentialVolumePlan.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				const newPlanId = result.data;
				v.getPotentialVolumePlanCreationDialog().setLoading(false);
				if (result.success) {
					me.onClosePotentialVolumePlanCreationDialog();
					me.onOpenVolumePlanDetail(newPlanId);

					const treeStore = vm.getStore('treepanelStore'),
						m = SDBP.modelGen.planning.common.PlanningTreeItemOTOModel.metadata,
						parentRecord = treeStore.findRecord(m.itemId.name, parentNodeId);

					if (parentRecord) {
						me.onItemExpand(parentRecord, function () {
							const newItem = treeStore.findRecord(m.itemId.name, newPlanId);
							if (newItem) {
								vm.set('selectedTreeRecord', newItem);
							}
						});
					}

				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onForecastVolumePlanCreationSave: function () {
		const me = this,
			v = this.getView(),
			vm = me.getViewModel(),
			/** @type {SDBP.planning.volume.forecast.NewVolumeForecastPlanOTO} data */
			data = vm.get('forecastVolumePlanCreationData'),
			parentNodeId = data.planningInstrumentInputId,
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('forecastVolumePlanCreationData'), SDBP.modelGen.planning.volume.forecast.NewVolumeForecastPlanITOModel.metadata);

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'planning/createVolumeForecastPlan.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				const newPlanId = result.data;
				if (result.success) {
					me.onCloseForecastVolumePlanCreationDialog();
					me.onOpenVolumePlanDetail(newPlanId);

					const treeStore = vm.getStore('treepanelStore'),
						m = SDBP.modelGen.planning.common.PlanningTreeItemOTOModel.metadata,
						parentRecord = treeStore.findRecord(m.itemId.name, parentNodeId);

					if (parentRecord) {
						me.onItemExpand(parentRecord, function () {
							const newItem = treeStore.findRecord(m.itemId.name, newPlanId);
							if (newItem) {
								vm.set('selectedTreeRecord', newItem);
							}
						});
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onCreatePlanningInstrument: function () {
		const me = this,
			vm = me.getViewModel();
		const planingItemType = vm.get('selectedTreeRecord').get(SDBP.modelGen.planning.common.PlanningInstrumentItemOTOModel.metadata.planingItemType.name);
		switch (planingItemType) {
			case SDBP.EnumMetadata.planning.PlanningItemType.constants.MONTHLY_PLANNING_INSTRUMENT.name:
				me.onCreateMonthlyPlanningInstrument();
				break;
			case SDBP.EnumMetadata.planning.PlanningItemType.constants.FORECAST_PLANNING_INSTRUMENT.name:
				me.onCreateForecastPlanningInstrument();
				break;
		}
	},

	onCreateForecastPlanningInstrument: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		/** @type {SDBP.planning.common.NewForecastPlanningInstrumentInputITOModel} data */
		let params = {
			forecastPlanningInstrumentId: vm.get('contextMenuNodeId'),
			inputName: vm.get('inputName'),
			planningTreeConfigurationId: vm.get('planningTreeConfigurationId')
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'planning/createForecastPlanningInstrumentInput.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				const data = result.data;

				if (result.success && data) {
					let node = vm.getStore('treepanelStore').getById(vm.get('contextMenuNodeId'));

					node.appendChild(data);
					node.expand();

					me.onCloseDialog();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onCreateMonthlyPlanningInstrument: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		/** @type {SDBP.planning.common.NewMonthlyPlanningInstrumentInputITO} data */
		let params = {
			monthlyPlanningInstrumentId: vm.get('contextMenuNodeId'),
			inputName: vm.get('inputName'),
			planningTreeConfigurationId: vm.get('planningTreeConfigurationId')
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'planning/createMonthlyPlanningInstrumentInput.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				const data = result.data;

				if (result.success && data) {
					let node = vm.getStore('treepanelStore').getById(vm.get('contextMenuNodeId'));

					node.appendChild(data);
					node.expand();

					me.onCloseDialog();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onEditPlanningInstrument: function () {
		const me = this,
			vm = me.getViewModel();
		const planingItemType = vm.get('selectedTreeRecord').get(SDBP.modelGen.planning.common.PlanningInstrumentItemOTOModel.metadata.planingItemType.name);
		switch (planingItemType) {
			case SDBP.EnumMetadata.planning.PlanningItemType.constants.MONTHLY_PLANNING_INSTRUMENT_INPUT.name:
				me.onEditMonthlyPlanningInstrument();
				break;
			case SDBP.EnumMetadata.planning.PlanningItemType.constants.FORECAST_PLANNING_INSTRUMENT_INPUT.name:
				me.onEditForecastPlanningInstrument();
				break;
		}
	},

	onEditForecastPlanningInstrument: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		/** @type {SDBP.planning.common.ChangedForecastPlanningInstrumentInputITO} data */
		let params = {
			forecastPlanningInstrumentInputId: vm.get('contextMenuNodeId'),
			inputName: vm.get('inputName'),
			planningTreeConfigurationId: vm.get('planningTreeConfigurationId'),
			changeTimestamp: vm.get('contextMenuNodeChangeTimestamp')
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'planning/modifyForecastPlanningInstrumentInput.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				const data = result.data;

				if (result.success) {
					let node = vm.getStore('treepanelStore').getById(vm.get('contextMenuNodeId')),
						parentNode = node.parentNode;

					parentNode.replaceChild(data, node);

					me.onCloseDialog();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onEditMonthlyPlanningInstrument: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		/** @type {SDBP.planning.common.ChangedMonthlyPlanningInstrumentInputITO} data */
		let params = {
			monthlyPlanningInstrumentInputId: vm.get('contextMenuNodeId'),
			inputName: vm.get('inputName'),
			planningTreeConfigurationId: vm.get('planningTreeConfigurationId'),
			changeTimestamp: vm.get('contextMenuNodeChangeTimestamp')
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'planning/modifyMonthlyPlanningInstrumentInput.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				const data = result.data;

				if (result.success) {
					let node = vm.getStore('treepanelStore').getById(vm.get('contextMenuNodeId')),
						parentNode = node.parentNode;

					parentNode.replaceChild(data, node);

					me.onCloseDialog();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onRemoveFavoriteFromFavourites: function () {
		this.setFavoriteFlag(false, this.getViewModel().get('selectedFavouriteRecord'));
	},

	onAddFavoriteFromHistory: function () {
		this.setFavoriteFlag(true, this.getViewModel().get('selectedHistoryRecord'));
	},

	onRemoveFavoriteFromHistory: function () {
		this.setFavoriteFlag(false, this.getViewModel().get('selectedHistoryRecord'));
	},

	onAddFavoriteFromPublishedPlanning: function () {
		this.setFavoriteFlag(true, this.getViewModel().get('selectedPublishedPlanningRecord'));
	},

	onRemoveFavoriteFromPublishedPlanning: function () {
		this.setFavoriteFlag(false, this.getViewModel().get('selectedPublishedPlanningRecord'));
	},

	onAddFavoriteFromTree: function () {
		this.setFavoriteFlag(true, this.getViewModel().get('selectedTreeRecord'));
	},

	onRemoveFavoriteFromTree: function () {
		this.setFavoriteFlag(false, this.getViewModel().get('selectedTreeRecord'));
	},

	setFavoriteFlag: function (flag, record) {

		if (!record) {
			return;
		}

		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			id = record.getId();

		const params = {
			planningSheetId: id,
			favourite: flag
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'planning/setPlanningSheetFavouriteFlag.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {

				if (result.success) {

					// favourite grid
					const fMeta = SDBP.modelGen.planning.common.FavouritePlanningSheetItemOTOModel.metadata;

					record.set(fMeta.favourite.name, flag);

					const favouritesStore = vm.getStore('favouritesStore'),
						favouriteRecord = favouritesStore.findRecord(fMeta.planningSheetId.name, id);

					if (flag) {
						if (!favouriteRecord) {
							favouritesStore.add(Ext.clone(record));
						}
					} else {
						if (favouriteRecord) {
							favouritesStore.remove(favouriteRecord);
						}
					}

					// history grid
					const historyStore = vm.getStore('historyStore'),
						historyItem = historyStore.findRecord(fMeta.planningSheetId.name, id);

					if (historyItem) {
						historyItem.set(fMeta.favourite.name, flag);
					}

					// published Planning grid
					const publishedPlanningStore = vm.getStore('publishedPlanningStore'),
						publishedPlanningItem = publishedPlanningStore.findRecord(fMeta.planningSheetId.name, id);

					if (publishedPlanningItem) {
						publishedPlanningItem.set(fMeta.favourite.name, flag);
					}

					// tree
					const tMeta = SDBP.modelGen.planning.common.PlanningSheetItemOTOModel.metadata,
						treepanelStore = vm.getStore('treepanelStore'),
						treeRecord = treepanelStore.findRecord(fMeta.planningSheetId.name, id);

					if (treeRecord) {
						treeRecord.set(tMeta.favourite.name, flag);
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();

	},

	onTreePanelContextMenu: function (cmp, td, cellIndex, node, tr, rowIndex, e) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			nodeType = node.get(SDBP.modelGen.planning.common.PlanningYearItemOTOModel.metadata.planingItemType.name);

		e.preventDefault();
		e.stopPropagation();

		if (nodeType === SDBP.EnumMetadata.planning.PlanningItemType.constants.MONTHLY_PLANNING_INSTRUMENT.name ||
			nodeType === SDBP.EnumMetadata.planning.PlanningItemType.constants.MONTHLY_PLANNING_INSTRUMENT_INPUT.name ||
			nodeType === SDBP.EnumMetadata.planning.PlanningItemType.constants.PLANNING_SHEET.name
		) {
			vm.set('contextMenuNodeType', nodeType);
			vm.set('contextMenuNodeId', node.getId());
			vm.set('planningInputCreationPermissionLevel', node.get(SDBP.modelGen.planning.common.MonthlyPlanningInstrumentItemOTOModel.metadata.planningInputCreationPermissionLevel.name));
			vm.set('planningInputModificationPermissionLevel', node.get(SDBP.modelGen.planning.common.MonthlyPlanningInstrumentInputItemOTOModel.metadata.planningInputModificationPermissionLevel.name));
			vm.set('potentialVolumePlanCreationPermissionLevel', node.get(SDBP.modelGen.planning.common.MonthlyPlanningInstrumentInputItemOTOModel.metadata.potentialVolumePlanCreationPermissionLevel.name));
			vm.set('contextMenuNodeChangeTimestamp', node.get(SDBP.modelGen.planning.common.ChangedMonthlyPlanningInstrumentInputITOModel.metadata.changeTimestamp.name));
			vm.set('inputName', node.get(SDBP.modelGen.planning.common.PlanningYearItemOTOModel.metadata.name.name));

			v.getTreepanelContextMenu().showAt(e.getXY());
		} else if (nodeType === SDBP.EnumMetadata.planning.PlanningItemType.constants.FORECAST_PLANNING_INSTRUMENT.name ||
			nodeType === SDBP.EnumMetadata.planning.PlanningItemType.constants.FORECAST_PLANNING_INSTRUMENT_INPUT.name) {
			vm.set('contextMenuNodeType', nodeType);
			vm.set('contextMenuNodeId', node.getId());
			vm.set('planningInputCreationPermissionLevel', node.get(SDBP.modelGen.planning.common.ForecastPlanningInstrumentItemOTOModel.metadata.planningInputCreationPermissionLevel.name));
			vm.set('planningInputModificationPermissionLevel', node.get(SDBP.modelGen.planning.common.ForecastPlanningInstrumentInputItemOTOModel.metadata.planningInputModificationPermissionLevel.name));
			vm.set('potentialVolumePlanCreationPermissionLevel', node.get(SDBP.modelGen.planning.common.ForecastPlanningInstrumentInputItemOTOModel.metadata.forecastPlanCreationPermissionLevel.name));
			vm.set('contextMenuNodeChangeTimestamp', node.get(SDBP.modelGen.planning.common.ChangedForecastPlanningInstrumentInputITOModel.metadata.changeTimestamp.name));
			vm.set('inputName', node.get(SDBP.modelGen.planning.common.PlanningYearItemOTOModel.metadata.name.name));

			v.getTreepanelContextMenu().showAt(e.getXY());
		}
	},

	onTreeCellDoubleClick: function (comp, el, cellIndex, record) {
		if (record.get(SDBP.modelGen.planning.common.PlanningYearItemOTOModel.metadata.planingItemType.name) ===
			SDBP.EnumMetadata.planning.PlanningItemType.constants.PLANNING_SHEET.name) {
			this.onOpenVolumePlanDetail(record.getId(), record.get(SDBP.modelGen.planning.common.PlanningSheetItemOTOModel.metadata.planningSheetType.name));
		}
	},

	onGridCellDoubleClick: function (comp, el, cellIndex, record) {
		this.onOpenVolumePlanDetail(record.getId(), record.get(SDBP.modelGen.planning.common.PlanningSheetItemOTOModel.metadata.planningSheetType.name));
	},

	/**
	 * @param {String} id - record id
	 * @param {String} planningSheetType {@link  SDBP.EnumMetadata.planning.PlanningSheetType}
	 */
	onOpenVolumePlanDetail: function (id, planningSheetType) {
		switch (planningSheetType) {
			case SDBP.EnumMetadata.planning.PlanningSheetType.constants.POTENTIAL_VOLUME.name:
				this.openPotentialVolumePlanDetail(id);
				break;
			case SDBP.EnumMetadata.planning.PlanningSheetType.constants.VOLUME.name:
				this.openForecastVolumePlanDetail(id);
				break;
		}
	},

	visitPlanningSheet: function (id){
		const vm = this.getViewModel(),
			params = {
				planningSheetId: id
			}

		BC.utils.RequestUtils
			.ajax({
				url: 'planning/visitPlanningSheet.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type {SDBP.planning.common.PlanningSheetVisitHistoryItemOTO} */
				const data = result.data;

				if (result.success && data) {
					vm.getStore('historyStore').loadRawData(data);
				}
			}).done();
	},

	openPotentialVolumePlanDetail: function (id) {
		this.visitPlanningSheet(id);
		SDBP.MainTabPanel.openVolumePlanDetail(id);
	},

	openForecastVolumePlanDetail: function (id) {
		const vm = this.getViewModel(),
			v = this.getView(),
			params = {
				aValue: id
			};

		this.visitPlanningSheet(id);
		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'planning/getVolumeForecastPlanDetail.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type {SDBP.planning.volume.forecast.VolumeForecastPlanDetailOTO} */
				const data = result.data;

				if (result.success && data) {
					vm.set('forecastVolumePlanDetailData', data);
					vm.set('onVolumeForecastPlanPublishingPermissionLevel', data.volumeForecastPlanPublishingPermissionLevel);
					vm.set('onVolumeForecastPlanDataExportPermissionLevel', data.volumeForecastPlanDataExportPermissionLevel);
					v.getForecastVolumePlanDetailDialog().show();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/** @private */
	createTooltipAttrs: function (record) {
		const m = SDBP.modelGen.planning.common.PlanningSheetItemOTOModel.metadata,
			format = function (title, field) {
				let value = record.get(field.name);

				if (value instanceof Date) {
					value = Ext.Date.format(value, BC.utils.DateUtils.formats.SERVER);
				}
				return '<tr><td><b>' + title + '</b></td><td> ' + value + '</td></tr>';
			};

		let tooltip = '<table class=\'grid-tooltip-table\'>';
		tooltip += format(SDBP.i18n.text.NAME, m.planningSheetFullName);
		tooltip += format(SDBP.i18n.text.ERSTELLT_AM, m.createdAt);
		tooltip += format(SDBP.i18n.text.ERSTELLT_DURCH, m.createdByUserName);
		tooltip += format(SDBP.i18n.text.view.planning.PlanningTabController.tooltip.LABEL, m.changedAt);
		tooltip += format(SDBP.i18n.text.LETZTE_ANDERUNG_DURCH, m.changedByUserName);
		tooltip += '</table>';

		return 'data-qtip="' + tooltip + '" data-qtitle="' + BC.i18n.text.common.dlg.info.TITLE + '"';

	},

	/** @param {SDBP.planning.common.PlanningSheetItemOTO} record */
	treeItemRenderer: function (value, metaData, record) {
		const m = SDBP.modelGen.planning.common.PlanningSheetItemOTOModel.metadata;

		if (record.get(m.planingItemType.name) === SDBP.EnumMetadata.planning.PlanningItemType.constants.PLANNING_SHEET.name) {
			metaData.tdCls = 'favouritable-tree';
			metaData.tdCls += record.get(m.favourite.name) ? ' isFavourite' : '';

			metaData.tdAttr = this.createTooltipAttrs(record);
		}
		return value;
	},

	/** @param {SDBP.planning.common.PlanningSheetItemOTO | SDBP.planning.common.FavouritePlanningSheetItemOTO} record */
	gridItemRenderer: function (value, metaData, record) {
		const m = SDBP.modelGen.planning.common.PlanningSheetItemOTOModel.metadata;
		metaData.tdCls = 'favouritable-grid';
		metaData.tdCls += record.get(m.favourite.name) ? ' isFavourite' : '';

		metaData.tdAttr = this.createTooltipAttrs(record);
		return value;

	},
	onPublishedPlanningContextMenu: function (cmp, td, cellIndex, node, tr, rowIndex, e) {
		const me = this,
			v = me.getView();

		e.preventDefault();
		e.stopPropagation();

		v.getPublishedPlanningContextMenu().showAt(e.getXY());

	},
	onFavouriteContextMenu: function (cmp, td, cellIndex, node, tr, rowIndex, e) {
		const me = this,
			v = me.getView();

		e.preventDefault();
		e.stopPropagation();

		v.getFavouriteContextMenu().showAt(e.getXY());

	},
	onHistoryContextMenu: function (cmp, td, cellIndex, node, tr, rowIndex, e) {

		const me = this,
			v = me.getView();

		e.preventDefault();
		e.stopPropagation();

		v.getHistoryContextMenu().showAt(e.getXY());

	},
	downloadDocument: function (value) {
		BC.utils.ResourceUtils.downloadDocument("system/readDocument.downmedia",
			{ "docId": value.id },
			true,
			null
		);
	},
	onVolumeForecastPlanTemplateExport: function () {
		const vm = this.getViewModel(),
			data = vm.get('forecastVolumePlanCreationData'),
			parentNodeId = data.planningInstrumentInputId,
			params = {
				planningInstrumentInputId: parentNodeId,
				dataSourceType: vm.get('dataSourceType')
			};

		BC.utils.ResourceUtils.generateAndDownloadDocument(
			{
				tContext: vm.get('tContext'),
				requestConfig: {
					url: 'planning/readVolumeForecastPlanTemplateAsyncProcess.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params)
				}
			},
			true
		);
	},
	onForecastVolumeDataSourceChange: function (cmp, newVal, oldVal) {
		const vm = this.getViewModel(),
			v = this.getView();
		vm.set('dataSourceType', newVal);
		if (!Ext.isEmpty(oldVal.id) && !Ext.isEmpty(newVal.id)) {
			vm.set('forecastVolumePlanCreationData.document', null);
			v.lookupReference('forecastVolumePlanCreationDialogFileUploadField').reset();
		}
	},

	onPublishVolumeForecastPlan: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			data = vm.get('forecastVolumePlanDetailData'),
			params = {
				volumeForecastPlanId: data.volumeForecastPlanId,
				changeTimestamp: data.changeTimestamp
			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'planning/publishVolumeForecastPlan.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type {SDBP.planning.common.PublishedPlanningSheetItemOTO[]} */
				const resData = result.data;

				if (result.success && resData) {
					vm.getStore('publishedPlanningStore').loadRawData(resData);
					me.openForecastVolumePlanDetail(data.volumeForecastPlanId);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onForecastPlanDataExport: function () {
		const vm = this.getViewModel(),
			data = vm.get('forecastVolumePlanDetailData'),
			volumeForecastPlanId = data.volumeForecastPlanId,
			params = { volumeForecastPlanId: volumeForecastPlanId };

		BC.utils.ResourceUtils.generateAndDownloadDocument(
			{
				tContext: vm.get('tContext'),
				requestConfig: {
					url: 'planning/readVolumeForecastPlanDataExportAsyncProcess.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params)
				}
			},
			true
		);
	}
});