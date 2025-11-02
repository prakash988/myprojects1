/**
 * CompetitionSaleRegistrationListWidgetController
 *
 * @author Sreeraj Rajappan
 * @since 23-01-2019
 */
Ext.define('SDSC.community.widgets.competition.SalesmanSaleRegistrationListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscSalesmanSaleRegistrationListWidgetController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'Ext.menu.Menu',
		'SDSC.i18n'
	],

	onRefresh: function () {
		var store = this.getStore('saleRegistrationListStore');
		if (store) {
			store.reload();
		}
	},

	onResponseData: function (store, result) {
		var me = this,
			vm = me.getViewModel();
		if (result.success && result.data) {
			/** @type {SDSC.sales.SaleRegistrationBrowseViewOTO} data */
			var data = result.data,
				/** @type {SDSC.common.RecordPositionInResultSetOTO} position */
				recordPosition = data.recordPosition,
				selectedRecord;

			vm.set('isActionColumnHidden', data.saleRegistrationActionDataViewingPermissionLevel !== BC.utils.BehaviorUtils.behaviors.ENABLED.name);
			vm.set('saleRegistrationCreationPermissionLevel', data.saleRegistrationCreationPermissionLevel);
			vm.set('saleRegistrationSearchingPermissionLevel', data.saleRegistrationSearchingPermissionLevel);
			vm.set('saleRegistrationListExportPermissionLevel', data.saleRegistrationListExportPermissionLevel);
			vm.set('uerAccountGroupExistenceNotificationViewingPermissionLevel', data.uerAccountGroupExistenceNotificationViewingPermissionLevel);

			if (recordPosition && recordPosition.isRecordFound) {
				if (recordPosition.page <= store.currentPage) {
					store.on({
						'load': function () {
							selectedRecord = store.getById(recordPosition.recordId);
							if (selectedRecord) {
								vm.set('selectedRecord', selectedRecord);
							}
						},
						single: true
					});
				} else {
					store.nextPage();
				}
			} else {
				vm.set('saleRegistrationId', null);
			}
		}
	},

	keyValueRenderer: function (val) {
		return Ext.isObject(val) ? val.text : val;
	},

	refreshRows: function (grid) {
		var columns = grid.query('gridrow');
		grid.setHeight(55);

		if (columns.length) {
			columns.forEach(function (column) {
				grid.setHeight(grid.getHeight() + 45);
				column.fireEvent('painted', column)
			})
		}

		if (!columns.length && grid.getStore().count()) {
			for (var i = 0; i < grid.getStore().count(); i++) {
				grid.setHeight(grid.getHeight() + 45);
			}
		}
	},

	onGridCellMenuTap: function (grid, info) {

		var me = this,
			vm = this.getViewModel(),
			v = me.getView(),
			record = info.record,
			saleRegistrationId = record.getId(),
			items = [];

		BC.utils.RequestUtils
			.ajax({
				url: 'salesRegistration/readSaleRegistrationActionData.json',
				tContext: vm.get('tContext'),
				params: {
					saleRegistrationId: saleRegistrationId
				}
			})
			.then(function (result) {
					/**
					 * @type {SDSC.sales.SaleRegistrationActionDataOTO} data
					 */
					var data = result.data;
					if (result.success && data) {

						if (data.saleRegistrationStatisticsViewingPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {

							items.push({
								text: SDSC.i18n.text.BEWERTUNGSDETAILS,
								iconCls: 'x-fal fa-info-circle',
								cls: 'pop-up-menu-button',
								handler: function () {
									const dlg = v.add({
										xtype: 'sdscSalesRegistrationStatisticsDialog',
										viewModel: {
											data: {
												saleRegistrationId: saleRegistrationId
											}
										},
									});
									dlg.show();
								}
							});
						}

					}

					if (data.saleRegistrationUpdatingPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
						items.push({
							text: SDSC.i18n.text.UPDATE,
							iconCls: 'x-fal fa-refresh',
							cls: 'pop-up-menu-button',
							handler: function () {
								BC.utils.RequestUtils
									.ajax({
										url: 'salesRegistration/updateSaleRegistration.json',
										tContext: vm.get('tContext'),
										params: {
											saleRegistrationId: saleRegistrationId
										}
									})
									.then(function (result) {
									})
									.done();
							}
						});
					}

					if (data.saleRegistrationDeletionPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
						items.push({
							text: SDSC.i18n.text.KEY130,
							iconCls: 'x-fal fa-trash',
							cls: 'pop-up-menu-button',
							handler: function () {
								BC.utils.MessageUtils.showDeleteConfirmation(function (choice) {
									if (choice === 'yes') {
										BC.utils.RequestUtils
											.ajax({
												url: 'salesRegistration/deleteSaleRegistration.json',
												tContext: vm.get('tContext'),
												params: {
													saleRegistrationId: saleRegistrationId
												}
											})
											.then(function (result) {
												if (result.success) {
													me.getStore('saleRegistrationListStore').remove(record);
												}
											})
											.done();
									}
								});
							}
						});

					}

					var currLoc = info.tool.element.getXY();

					if (items.length === 0) {
						items.push({
							html: '<span style="cursor: auto; padding-right: 2em;">' + SDSC.i18n.text.VERKAUF_KANN_NICHT_GEANDERT_WERDEN + '</span>'
						});
						currLoc[0] = currLoc[0] - 170; //menu overflows (not visible fully) when window is small
					} else {
						currLoc[0] = currLoc[0] - 110; //menu overflows (not visible fully) when window is small
					}

					var menu = Ext.create('Ext.menu.Menu', {
						items: items,
						listeners: {
							hide: function (menu) {
								menu.destroy()
							}
						}
					});

					menu.showAt.apply(menu, currLoc);
					info.event.stopEvent();
					return false;
				}
			)
			.done();

	},

	onResetFilter: function () {
		this.resetFilter();
		this.onRefresh();
	},

	/**
	 * @param {Number | null} [year]
	 * @param {BC.LocalizedEnumOTO | null} [saleRegistrationFilterType]
	 */
	resetFilter: function (year, saleRegistrationFilterType) {
		var vm = this.getViewModel();

		var c = this.lookupReference('filterYear');

		vm.set('year', year || null);
		vm.set('saleRegistrationFilterType', saleRegistrationFilterType || SDSC.EnumMetadata.sale.SaleRegistrationFilterType.constants.ALL_SALES.name);
		vm.notify();
	},

	onExecuteFilter: function () {
		this.onRefresh();
	},

	/**
	 *
	 * @param dialog
	 * @param {SDSC.common.RecordPositionInResultSetOTO} position
	 * @param {Number | null} year
	 * @param {BC.LocalizedEnumOTO | null} saleRegistrationFilterType
	 */
	onSalesRegistrationCreated: function (position, year, saleRegistrationFilterType) {
		if (!position.isRecordFound) {
			return;
		}
		var grid = this.getView().down('grid'),
			vm = this.getViewModel(),
			store = this.getStore('saleRegistrationListStore'),
			origPageSize = store.getPageSize();

		this.resetFilter(year, saleRegistrationFilterType);

		// this.redirectTo(SDSC.EnumMetadata.view.ViewType.constants.SALE_REGISTRATION_LIST.routeName + '/' +
		// 	Ext.util.Base64.encode(Ext.JSON.encode({ saleRegistrationId: position.recordId })),
		// 	true);

		store.setPageSize(position.page * origPageSize);
		store.currentPage = 1;
		store.load(function (records, operation, success) {
			store.setPageSize(origPageSize);
			store.currentPage = position.page;
			var record = store.getById(position.recordId) || null;
			vm.set('selectedRecord', record);
			if (record) {
				// grid.scrollToRecord(record);   //it doesn't wok here - grid doesn't have own scrollbar
				var gridRow = grid.getAt(grid.mapToViewIndex(record));
				document.getElementById(gridRow.id).scrollIntoView();
			}
		});
	}



});

