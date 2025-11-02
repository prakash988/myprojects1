/**
 * UserAccountGroupList Widget Controller
 *
 * @author simon.kohout
 * @since 03.12.2019
 */
Ext.define('SDSC.community.widgets.admin.UserAccountGroupListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscUserAccountGroupListWidgetController',

	uses: [
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'BC.utils.TaskUtils',
		'SDSC.modelGen.admin.UserAccountGroupCreationDataITOModel'
	],

	onRefresh: function () {
		let store = this.getStore('userAccountGroupListStore');
		if (store) {
			store.reload();
		}
	},

	onUserAccountGroupListResponseData: function (store, result) {
		let vm = this.getViewModel();
		if (result.success && result.data) {
			vm.set('userAccountGroupListExportPermissionLevel', result.data.userAccountGroupListExportPermissionLevel);
		}
	},

	onUserAccountGroupDelete: function (grid, info) {
		let me = this,
			vm = this.getViewModel(),
			record = info.record,
			recordId = record.getId();

		BC.utils.MessageUtils.showDeleteConfirmation(function (choice) {
			if (choice === 'yes') {
				BC.utils.TaskUtils.runTaskProcess({
					processTitle: '',
					requestConfig: {
						url: 'admin/deleteUserAccountGroup.json',
						params: {
							userAccountGroupId: recordId
						}
					},
					tContext: vm.get('tContext'),
					finishCallbackFn: function (data, isSuccess) {
						if (isSuccess === true) {
							me.onRefresh();
						}
					}
				}, true);
			}
		});

	},

	showUserAccountGroupDialog: function () {
		let v = this.getView(),
			vm = this.getViewModel(),
			dialog = v.getUserAccountGroupCreationDialogDialog();

		vm.set('masterSalesman', null);
		vm.set('slaveSalesman', null);

		vm.notify();
		dialog.show();
	},

	onUserGroupAccountCreation: function (cmp) {
		if (!cmp.up('bcFormPanel').validate()) {
			return
		}

		let me = this,
			v = me.getView(),
			vm = this.getViewModel(),
			userAccountGroupCreationDataITO = me.createUserAccountGroupCreationDataITO(),
			dialog = v.getUserAccountGroupCreationDialogDialog();

		BC.utils.TaskUtils.runTaskProcess({
			processTitle: '',
			requestConfig: {
				url: 'admin/createUserAccountGroup.json',
				params: BC.utils.RequestUtils.encodeRequestParams(userAccountGroupCreationDataITO)
			},
			tContext: vm.get('tContext'),
			finishCallbackFn: function (data, isSuccess) {
				if (isSuccess === true) {
					dialog.destroy();
					me.onRefresh();
				}
			}
		}, true);

	},


	createUserAccountGroupCreationDataITO: function () {
		let vm = this.getViewModel(),
			masterSalesman = BC.utils.RecordUtils.idOf(vm.get('masterSalesman')),
			slaveSalesman = BC.utils.RecordUtils.idOf(vm.get('slaveSalesman')),
			/** @type {SDSC.admin.UserAccountGroupCreationDataITO} */
			userAccountGroupCreationDataITO = BC.utils.RecordUtils.createNullTOByMetadata(SDSC.modelGen.admin.UserAccountGroupCreationDataITOModel.metadata);

		userAccountGroupCreationDataITO.masterSalesmanId = BC.utils.RecordUtils.idOf(masterSalesman);
		userAccountGroupCreationDataITO.slaveSalesmanId = BC.utils.RecordUtils.idOf(slaveSalesman);

		return userAccountGroupCreationDataITO;
	}

});