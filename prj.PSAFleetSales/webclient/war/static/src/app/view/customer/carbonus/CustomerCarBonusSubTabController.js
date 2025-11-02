/**
 * Customer AddressSubTab Controller
 *
 * @author Adam Dressler
 * @since 02-15-2018
 */
Ext.define('PSAFS.view.customer.carbonus.CustomerCarBonusSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerCarBonusSubTabController',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.car.CarBonusApplicationBrowseViewOTOModel'
	],

	onRefresh: function () {
		var store = this.getViewModel().getStore('customerCarBonusStoreDetail');
		if (store) {
			store.reload()
		}
	},

	onCustomerCarBonusStorereponseData: function(store, data){
		var metadata = PSAFS.modelGen.car.CarBonusApplicationBrowseViewOTOModel.metadata,
			/** @type {PSAFS.car.CarBonusApplicationBrowseViewOTO} */
			d = data.data;

		// this.getViewModel().set(metadata.carBonusApplicationListExportPermissionLevel.name, d.carBonusApplicationListExportPermissionLevel);
		this.getViewModel().set(metadata.carBonusApplicationListExportPermissionLevel.name, 'ENABLED');
		this.getViewModel().set('pdfColumnHidden', d.carBonusApplicationReportGenerationPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name);
	},

	customerCarBonusStoreLoad: function (store, response) {
		var vm = this.getViewModel(),
			carBonusApplicationId = vm.get('carBonusApplicationId'),
			opvConfig = {};


		if (carBonusApplicationId) {

			var carBonusApplication = response.filter(function (bonus) {
				return bonus.get('carBonusApplicationId') === carBonusApplicationId
			});

			if (carBonusApplication.length) {
				carBonusApplication = carBonusApplication[0];
			}

			this.getViewModel().set('carBonusSelection', carBonusApplication);

			if (vm.get('workflowData.externalData.workflowType')
				=== PSAFS.EnumMetadata.extsys.OpvWorkflowType.constants.OPV_BUSINESS_CUSTOMER_NUMBER_FOUND_AND_CAR_BONUS_APPLICATION_ALREADY_EXISTS.name) {

				opvConfig = vm.get('workflowData.externalData');
				return
			}

			// remove carBonusApplicationId from viewModel to prevent opening dialog on next grid loading
			this.getViewModel().set('carBonusApplicationId', null);

			if (!this.preselectedRecordOpened) {
				this.preselectedRecordOpened = true;
				this.onBtnDetail();
			}

			// remove carBonusApplicationId from next grid loading (e.g. refresh, paging)
			delete store.proxy.extraParams.carBonusApplicationId;
		}

		if (vm.get('customerWorkflowCode') === PSAFS.EnumMetadata.customer.CustomerWorkflowCode.constants.CUSTOMER_CAR_BONUS_APPLICATION_CREATION.name) {

			opvConfig = vm.get('workflowData.externalData');

			opvConfig.carBonusRecord = {
				customerWorkflowCode: vm.get('customerWorkflowCode'),
				orderNumber: opvConfig.opvCarOrderNumber,
				salesContractDate: opvConfig.opvSalesContractDate
			};

			this.getView().up('psafsCustomerDetailTab').lookupController().onNewCarBonus(opvConfig);

			vm.set('customerWorkflowCode', null);
		}
	},

	onBtnDetail: function () {
		var dlg = this.getView().getCarBonusDialog(),
			vm = dlg.lookupViewModel(),
			carBonusApplicationId = this.getViewModel().get('carBonusSelection.carBonusApplicationId');

		if (carBonusApplicationId) {
			vm.set({
				dlgCarBonusApplicationId: carBonusApplicationId,
				mandantContext: vm.get('mandantContext'),
				carBonusDlgMode: BC.utils.BehaviorUtils.modes.view
			});

			dlg.isLoaded = false;
			dlg.show();
		}
	}
});