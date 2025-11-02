/**
 * CustomerPerformanceBrowseTabController
 *
 * @author Sreeraj Rajappan
 * @since 13-03-2018
 */
Ext.define('PSAFS.view.customer.performance.CustomerPerformanceBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerPerformanceBrowseTabController',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.ComponentConstants',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'Ext.menu.Menu',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.CustomerPerformanceItemOTOModel',
		'PSAFS.modelGen.customer.performance.CustomerPerformanceBrowseViewOTOModel',
		'PSAFS.modelGen.session.UserSessionInfoOTOModel',
		'PSAFS.view.common.component.grid.GridUtils'
	],

	onRefresh: function () {
		var store = this.getViewModel().getStore('gridStore');

		if (store) {
			store.reload();
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data
	 */
	onGridStoreResponseData: function (store, data) {
		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

			var me = this,
				v = me.getView(),
				vm = me.getViewModel(),
				browseGrid = v.down('bcBrowseGridPanel'),
				/** @type {PSAFS.customer.performance.CustomerPerformanceBrowseViewOTO} */
				d = data.data,
				summaryData = d.data && d.data.length && d.data[0];

			PSAFS.view.common.component.grid.GridUtils.applyTplDataToGridHeaders(browseGrid, {
				previousYear: d.currentYear - 1,
				currentQuarter: me.resolveQuarterName(d.currentQuarter),
				currentYear: d.currentYear,
				nextYear: d.currentYear + 1
			});

			if (summaryData) {
				d.data.shift();
			} else {
				summaryData = {};
			}

			vm.set('summaryData', summaryData);
			vm.set('currentYear', d.currentYear);
			vm.set(PSAFS.modelGen.customer.performance.CustomerPerformanceBrowseViewOTOModel.metadata.customerPerformanceListExportPermissionLevel.name, d.customerPerformanceListExportPermissionLevel);
			vm.set(PSAFS.modelGen.customer.performance.CustomerPerformanceBrowseViewOTOModel.metadata.viewCarBonusApplicationListPermissionLevel.name, d.viewCarBonusApplicationListPermissionLevel);

		}, this);

	},

	resolveQuarterName: function (aQuarter) {

		if (!Ext.isNumber(aQuarter)) {
			return;
		}

		switch (aQuarter) {
			case 1 :
				return '01-03';
			case 2 :
				return '04-06';
			case 3 :
				return '07-09';
			case 4 :
				return '10-12';
			default :
				throw 'Invalid Quarter! ' + aQuarter;
		}
	},

	onClickSalesTargetDetail: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			customerId = Ext.isObject(vm.get('selectedRecord')) ? vm.get('selectedRecord').getId() : null,
			dlg = v.getCustomerSalesTargetDetailDialog();

		if (customerId) {
			dlg.lookupViewModel().set('selectedYear', vm.get('currentYear'));
			dlg.getController().onLoadDialog(customerId, BC.utils.BehaviorUtils.modes.view);
		}
	},

	customerLinkRenderer: function (value, opts, record) {
		var v = this.getView(),
			vm = this.getViewModel(),
			fCustomerPerformanceItemOTO = PSAFS.modelGen.customer.CustomerPerformanceItemOTOModel.metadata,
			customerId = record.get(fCustomerPerformanceItemOTO.customerId.name),
			customerNumber = record.get(fCustomerPerformanceItemOTO.businessCustomerNumber.name);

		return BC.utils.LinkUtils.generateLink(value, function () {

			PSAFS.MainTabPanel.openTab(Ext.apply({
					viewModel: {
						data: {
							customerId: customerId,
							mandantContext: vm.get('mandantContext'),
							customerNumber: customerNumber
						}
					}
				},
				v.getCustomerDetailTabConfig())
			)
		});
	},

	dealerLinkRenderer: function (value, opts, record) {
		var v = this.getView(),
			vm = this.getViewModel(),
			fCustomerPerformanceItemOTO = PSAFS.modelGen.customer.CustomerPerformanceItemOTOModel.metadata,
			dealerId = record.get(fCustomerPerformanceItemOTO.dealerId.name),
			dealerNumber = record.get(fCustomerPerformanceItemOTO.dealerNumber.name);

		if (BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.isDealerUser.name] === true) {

			return value;
		} else {

			return BC.utils.LinkUtils.generateLink(value, function () {

				PSAFS.MainTabPanel.openTab(Ext.apply({
						viewModel: {
							data: {
								dealerId: dealerId,
								mandantContext: vm.get('mandantContext'),
								customerNumber: dealerNumber
							}
						}
					},
					v.getDealerDetailTabConfig())
				)
			});
		}

	},

	contractLinkRenderer: function (value, opts, record) {
		var v = this.getView(),
			vm = this.getViewModel(),
			fCustomerPerformanceItemOTO = PSAFS.modelGen.customer.CustomerPerformanceItemOTOModel.metadata,
			customerId = record.get(fCustomerPerformanceItemOTO.customerId.name),
			cName = opts.column.dataIndex,
			metaData = PSAFS.modelGen.customer.CustomerPerformanceItemOTOModel.metadata,
			viewCarBonusApplicationListPermissionLevel = vm.get(PSAFS.modelGen.customer.performance.CustomerPerformanceBrowseViewOTOModel.metadata.viewCarBonusApplicationListPermissionLevel.name),
			gridConfigCode;

		switch (cName) {
			case metaData.previousYearFirstRegistrationDateBasedApplications.name :
				gridConfigCode = PSAFS.EnumMetadata.grid.CarBonusApplicationGridViewType.constants.PREVIOUS_YEAR_APPLICATIONS_BASED_ON_FIRST_REGISTRATION_DATE.name;
				break;
			case metaData.previousYearSalesContractDateBasedApplications.name :
				gridConfigCode = PSAFS.EnumMetadata.grid.CarBonusApplicationGridViewType.constants.PREVIOUS_YEAR_APPLICATIONS_BASED_ON_SALES_CONTRACT_DATE.name;
				break;
			case metaData.currentQuarterFirstRegistrationDateBasedApplications.name :
				gridConfigCode = PSAFS.EnumMetadata.grid.CarBonusApplicationGridViewType.constants.CURRENT_QUARTER_APPLICATIONS_BASED_ON_FIRST_REGISTRATION_DATE.name;
				break;
			case metaData.currentQuarterSalesContractDateBasedApplications.name :
				gridConfigCode = PSAFS.EnumMetadata.grid.CarBonusApplicationGridViewType.constants.CURRENT_QUARTER_APPLICATIONS_BASED_ON_SALES_CONTRACT_DATE.name;
				break;
			case metaData.currentYearFirstRegistrationDateBasedApplications.name :
				gridConfigCode = PSAFS.EnumMetadata.grid.CarBonusApplicationGridViewType.constants.CURRENT_YEAR_APPLICATIONS_BASED_ON_FIRST_REGISTRATION_DATE.name;
				break;
			case metaData.currentYearSalesContractDateBasedApplications.name :
				gridConfigCode = PSAFS.EnumMetadata.grid.CarBonusApplicationGridViewType.constants.CURRENT_YEAR_APPLICATIONS_BASED_ON_SALES_CONTRACT_DATE.name;
				break;

		}

		return viewCarBonusApplicationListPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name ?
			BC.utils.LinkUtils.generateLink(value, function () {

				PSAFS.MainTabPanel.openTab(Ext.apply({
						viewModel: {
							data: {
								customerId: customerId,
								mandantContext: vm.get('mandantContext'),
								gridConfigCode: gridConfigCode
							}
						}
					},
					v.getCustomerCarBonusBrowseTabConfig())
				)
			}) : value;
	},

	percentageRenderer: function (value) {
		return Ext.isEmpty(value) ? value : BC.utils.CommonUtils.numberFormat(value, BC.utils.ComponentConstants.numberFormat.decimal) + '%';
	},

	summaryPercentageRenderer: function (value) {
		return '<strong>' + BC.utils.CommonUtils.numberFormat(value ? value : 0, BC.utils.ComponentConstants.numberFormat.decimal) + '%' + '</strong>';
	},

	cSummaryRenderer: function (value) {
		return Ext.isEmpty(value) ? value : '<strong>' + value + '</strong>';
	},

	onPlannedYearSalesTargetDetail: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			customerId = Ext.isObject(vm.get('selectedRecord')) ? vm.get('selectedRecord').getId() : null,
			dlg = v.getCustomerSalesTargetDetailDialog(),
			aYear = vm.get('currentYear');

		aYear = parseInt(aYear);
		var nextYear = Ext.isNumber(aYear) ? aYear + 1 : null;

		if (customerId) {
			dlg.lookupViewModel().set('selectedYear', nextYear);
			dlg.getController().onLoadDialog(customerId, BC.utils.BehaviorUtils.modes.view);
		}
	},

	onCellContextMenu: function (view, cell, cellIndex, record, row, rowIndex, event) {
		var me = this,
			browseGrid = this.getView().down('bcBrowseGridPanel'),
			column = view.getHeaderByCell(cell),
			dataIndex = column.dataIndex,
			menu = Ext.create('Ext.menu.Menu', {
				items: [{
					text: BC.i18n.text.common.grid.menu.copyToFilter.TEXT,
					handler: function () {
						var field = browseGrid.getFilter().fields[cellIndex];
						if (field) {
							field.setValue(record.get(dataIndex));
						}
					}
				}, {
					text: BC.i18n.text.common.grid.menu.copyToFilterAndApply.TEXT,
					handler: function () {
						var field = browseGrid.getFilter().fields[cellIndex];
						if (field) {
							field.setValue(record.get(dataIndex));
							var filter = browseGrid.findPlugin('bcGridHeaderFilterPlugin');
							filter.setFilter(filter.getFilters());
						}
					}
				}, {
					text: PSAFS.i18n.text.customer.performance.menu.SELECTCURRENTYEAR,
					handler: function () {
						if (me.validSelectedRecord(record)) {
							browseGrid.fireEvent('itemdblclick', browseGrid, record);
						}
					}
				}, {
					text: PSAFS.i18n.text.customer.performance.menu.SELECTNEXTYEAR,
					handler: function () {
						if (me.validSelectedRecord(record)) {
							var v = me.getView(),
								vm = me.getViewModel(),
								aYear = vm.get('currentYear'),
								dlg = v.getCustomerSalesTargetDetailDialog();

							aYear = parseInt(aYear);
							var nextYear = Ext.isNumber(aYear) ? aYear + 1 : null;

							dlg.lookupViewModel().set('selectedYear', nextYear);
							dlg.getController().onLoadDialog(record.getId(), BC.utils.BehaviorUtils.modes.view);
						}
					}
				}]
			});

		menu.showAt.apply(menu, event.getXY());
		event.stopEvent();
		return false;
	},

	validSelectedRecord: function (record) {
		if (!record || record.get(PSAFS.modelGen.customer.CustomerPerformanceItemOTOModel.metadata.isTotal.name) === true) {
			BC.utils.MessageUtils.showNoRecordSelectedWarning();
			return false;
		}
		return true;
	}
});