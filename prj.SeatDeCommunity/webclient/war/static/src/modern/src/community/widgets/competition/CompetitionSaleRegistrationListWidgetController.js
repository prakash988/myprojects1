/**
 * CompetitionSaleRegistrationListWidgetController
 *
 * @author Sreeraj Rajappan
 * @since 30-01-2019
 */
Ext.define('SDSC.community.widgets.competition.CompetitionSaleRegistrationListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscCompetitionSaleRegistrationListWidgetController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'Ext.menu.Menu',
		'SDSC.i18n'
	],

	onRefresh: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/** @type {SDSC.competition.common.CompetitionContextDataOTO} */
			widgetContextData = v.getWidgetContextData();

		vm.set('competitionId', v.getWidgetContextData().competitionId);
		v.setTitle(widgetContextData.competitionName + ' > ' + SDSC.i18n.text.GEWERTETE_VERKAUFE);
		vm.notify();

		var store = vm.getStore('saleRegistrationListStore');

		if (store) {
			store.load();
		}
	},

	onResponseData: function (store, data) {
		var me = this,
			vm = me.getViewModel();

		data = data.data;

		vm.set('isActionColumnHidden', data.saleRegistrationStatisticsViewingPermissionLevel !== BC.utils.BehaviorUtils.behaviors.ENABLED.name);
		vm.set('competitionSaleRegistrationListExportPermissionLevel', data.competitionSaleRegistrationListExportPermissionLevel);
		vm.set('competitionName', data.competitionName);
		vm.set('uerAccountGroupExistenceNotificationViewingPermissionLevel', data.uerAccountGroupExistenceNotificationViewingPermissionLevel);
		vm.notify();
	},

	keyValueRenderer: function (val) {
		return Ext.isObject(val) ? val.text : val;
	},

	refreshRows: function (grid) {
		var columns = grid.query('gridrow');
		if (columns.length) {
			columns.forEach(function (column) {
				column.fireEvent('painted', column)
			})
		}
	},

	onGridCellMenuTap: function (grid, info) {

		var vm = this.getViewModel(),
			me = this,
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
								var dlg = Ext.create({
									xtype: 'sdscSalesRegistrationStatisticsDialog'
								});

								dlg.lookupViewModel().set('saleRegistrationId', saleRegistrationId);
								dlg.show();
							}
						});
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
							hide: function(menu) {menu.destroy()}
						}
					});


					menu.showAt.apply(menu, currLoc);
					info.event.stopEvent();
					return false;
				}
			})
			.done();

	}
});
