/**
 *
 * @author adam.dressler
 * @since 19.12.2018
 */
Ext.define('SDSC.community.widgets.competition.CompetitionRankingListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscCompetitionRankingListWidgetController',

	requires: [
		'BC.utils.RequestUtils',
		'SDSC.i18n',
		'SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel'
	],

	onRefresh: function () {
		var me = this,
			v = this.getView(),
			vm = this.getViewModel(),
			/** @type {SDSC.competition.common.CompetitionContextDataOTO} */
			widgetContextData = v.getWidgetContextData();

		vm.set('competitionId', widgetContextData.competitionId);
		vm.set('salesmanGroupSelection', null);
		vm.set('salesmanSelection', null);
		vm.set('salesmanSelectionId', null);
		vm.getStore('salesmanRankingStore') && vm.getStore('salesmanRankingStore').removeAll();

		v.setTitle(widgetContextData.competitionName + ' > ' + SDSC.i18n.text.MEINE_PLATZIERUNG);

		BC.utils.RequestUtils
			.ajax({
				url: 'competition/readRankingListData.json',
				tContext: vm.get('tContext'),
				params: {
					competitionId: vm.get('competitionId')
				}
			})
			.then(function (result) {
				/** @type {SDSC.competition.ranking.RankingListDataOTO} */
				var data = result.data;
				if (result.success && data) {
					vm.set('viewRankingTypeFilterPermissionLevel', data.viewRankingTypeFilterPermissionLevel);
					vm.set('viewSalesmanGroupDefinitionFilterPermissionLevel', data.viewSalesmanGroupDefinitionFilterPermissionLevel);
					vm.set('salesmanGroupSelection', data.salesmanGroupDefinitionId);
					vm.set('rankingTypeSelection', data.rankingType.id);
					vm.getStore('rankingTypeStore').loadData(data.availableRankingTypeList);
					vm.notify();

					var store = vm.getStore(data.rankingType.id.toLowerCase() + 'RankingStore');

					store.removeAll();
					store.page = 1;
					store.currentPage = 1;

					if (store.originalPageSize) {
						store.setPageSize(store.originalPageSize);
					}

					if (me.doLoad) {
						if (store) {
							v.setMasked(true);
							store.load(function () {
								v.setMasked(false);
							});
						}
					} else {
						me.doLoad = true;
					}
				}
			})
			.done();
	},

	doApplyFilter: function (salesmanGroupSelection) {
		var me = this,
			vm = this.getViewModel(),
			competitionId = vm.get('competitionId'),
			rankingType = vm.get('rankingTypeSelection') || '',
			store = vm.getStore(rankingType.toLowerCase() + 'RankingStore');

		if (store) {
			store.page = 1;
			store.currentPage = 1;
			store.load({
				params: {
					competitionId: competitionId,
					salesmanGroupDefinitionId: salesmanGroupSelection
				},
				callback: function () {
					store.page = 1;
					store.currentPage = 1;
					me.refreshRows(me.getView().lookupReference('salesmanGrid'));
				}
			})
		}
	},

	onApplyFilter: function (combo, selection) {
		if (!combo.hasFocus) {
			return
		}

		var vm = this.getViewModel(),
			rankingType = vm.get('rankingTypeSelection') || '',
			store = vm.getStore(rankingType.toLowerCase() + 'RankingStore');

		if (selection) {
			this.doApplyFilter(selection)
		} else {
			if (store) {
				store.removeAll();
			}
		}
	},

	refreshRows: function (grid) {
		var columns = grid.query('gridrow');

		if (columns.length) {
			columns.forEach(function (column) {
				column.fireEvent('painted', column)
			})
		}

		if (!columns.length && grid.getStore().count()) {
			for (var i = 0; i < grid.getStore().count(); i++) {
				grid.setHeight(grid.getHeight() + 45);
			}
		}
	},

	onDistrictRankingData: function (store, response) {
		var vm = this.getViewModel(),
			data = response.data;

		vm.set('districtRankingListExportPermissionLevel', data.districtRankingListExportPermissionLevel)
	},

	onRegionRankingData: function (store, response) {
		var vm = this.getViewModel(),
			data = response.data;

		vm.set('regionRankingListExportPermissionLevel', data.regionRankingListExportPermissionLevel)
	},

	/**
	 * @param {Ext.grid.Row} el
	 */
	onRankingListRowPainted: function (el) {
		/** @type {SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel} */
		var record = el.getRecord();

		if (el.isXType('gridrow')) {
			var highlightedType = record.get(SDSC.modelGen.competition.ranking.SalesmanRankingItemOTOModel.metadata.highlightedType.name);
			var c = SDSC.EnumMetadata.competition.ranking.HighlightedRankingType.constants;

			if (record.getId() === this.getViewModel().get('salesmanSelectionId')) {
				var element = document.getElementById(el.id);

				if (el.isPainted()) {
					element.scrollIntoView({ block: 'center' });
				} else {
					el.on('painted', function () {
						element.scrollIntoView({ block: 'center', behavior: 'smooth' });
					});
				}
			}

			el.removeCls('ranking-list-hightighted-type-winner');
			el.removeCls('ranking-list-hightighted-type-winner-contender');

			switch (highlightedType) { // -> SDSC.EnumMetadata.competition.ranking.HighlightedRankingType
				case c.WINNER.name:
					el.addCls('ranking-list-hightighted-type-winner'); // -> background-color: #f0f0f0;
					break;
				case c.WINNER_CONTENDER.name:
					el.addCls('ranking-list-hightighted-type-winner-contender'); // -> background-color: #fafafa;
					break;
				default:
					el.removeCls('ranking-list-hightighted-type-winner');
					el.removeCls('ranking-list-hightighted-type-winner-contender');
			}
		}
	},

	onSalesmanRankingStoreResponseData: function (store, response) {
		var me = this,
			view = this.getView(),
			vm = this.getViewModel(),
			data = response.data,
			grid = this.getView().lookupReference('salesmanGrid'),
			selectedSalesmanRecordPosition = data.selectedSalesmanRecordPosition,
			origPageSize = store.getPageSize(),
			salesmanSelection = vm.get('salesmanSelection'),
			salesmanSelectionId = salesmanSelection && salesmanSelection.id,
			selectedSalesman, newPageSize;

		selectedSalesman = selectedSalesmanRecordPosition && data.data.filter(function (salesman) {
			return salesman.salesmanId === selectedSalesmanRecordPosition.recordId
		})[0];

		if (selectedSalesmanRecordPosition) {
			newPageSize = selectedSalesmanRecordPosition.page * origPageSize;
			vm.set('salesmanSelectionId', selectedSalesmanRecordPosition.recordId);
		}

		vm.set('salesmanContextSelectionPermissionLevel', data.salesmanContextSelectionPermissionLevel);
		vm.set('salesmanRankingListExportPermissionLevel', data.salesmanRankingListExportPermissionLevel);

		if (selectedSalesman && salesmanSelectionId !== selectedSalesmanRecordPosition.recordId) {
			store.on('load', function () {
				grid.deselectAll();
				var record = store.getById(selectedSalesmanRecordPosition.recordId) || null;
				vm.set('salesmanSelection', record);
				vm.notify();
				store.page = selectedSalesmanRecordPosition.page;
				store.currentPage = selectedSalesmanRecordPosition.page;
				var gridRow = grid.getAt(grid.mapToViewIndex(record));
				if (gridRow) {
					document.getElementById(gridRow.id).scrollIntoView();
					me.refreshRows(grid);
				}
			}, me, { single: true });
		} else if (data.selectedSalesmanRecordPosition && data.selectedSalesmanRecordPosition.isRecordFound
			&& data.selectedSalesmanRecordPosition
			&& salesmanSelectionId !== selectedSalesmanRecordPosition.recordId) {
			store.setPageSize(newPageSize);

			grid.currentPluginPage = selectedSalesmanRecordPosition.page;

			view.setMasked(true);
			store.suspendEvent('responsedata');

			store.loadPage(1, {
				scope: this,
				callback: function () {
					store.resumeEvent('responsedata');
					grid.deselectAll();
					store.page = selectedSalesmanRecordPosition.page;
					store.currentPage = selectedSalesmanRecordPosition.page;

					var record = store.getById(selectedSalesmanRecordPosition.recordId) || null;
					if (record) {
						vm.set('salesmanSelection', record);
						vm.notify();
						var gridRow = grid.getAt(grid.mapToViewIndex(record));
						if (gridRow) {
							document.getElementById(gridRow.id).scrollIntoView();
							me.refreshRows(grid);
						}
						view.setMasked(false);
					} else {
						view.setMasked(false);
					}
				}
			});
		}
	}
});