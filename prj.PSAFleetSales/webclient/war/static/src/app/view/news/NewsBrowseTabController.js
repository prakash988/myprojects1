/**
 * News Browse tab Controller
 *
 * @author Adam Dressler
 * @since 05-12-2017
 */
Ext.define('PSAFS.view.news.NewsBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsNewsBrowseTabController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'BC.utils.RecordUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.news.ChangedNewsITOModel',
		'PSAFS.modelGen.news.NewsBrowseViewOTOModel',
		'PSAFS.modelGen.news.NewsDetailOTOModel'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		var vm = this.getViewModel(),
			metadata = PSAFS.modelGen.news.NewsBrowseViewOTOModel.metadata,
			/** @type {PSAFS.news.NewsBrowseViewOTO} */
			d = data.data;

		vm.set(metadata.newsCreationPermissionLevel.name, d.newsCreationPermissionLevel);
		vm.set(metadata.newsModificationPermissionLevel.name, d.newsModificationPermissionLevel);
		vm.set(metadata.newsViewingPermissionLevel.name, d.newsViewingPermissionLevel);
	},

	onBtnNew: function () {
		this.showDetailDlg(BC.utils.BehaviorUtils.modes.create);
	},

	onBtnDetail: function () {
		var permissionLevel = this.getViewModel().get(PSAFS.modelGen.news.NewsBrowseViewOTOModel.metadata.newsViewingPermissionLevel.name);
		if (permissionLevel !== BC.EnumMetadata.permissionLevel.constants.HIDDEN.name &&
			permissionLevel !== BC.EnumMetadata.permissionLevel.constants.DISABLED.name) {
			this.showDetailDlg(BC.utils.BehaviorUtils.modes.view);
		}
	},

	onBtnEdit: function () {
		this.showDetailDlg(BC.utils.BehaviorUtils.modes.edit);
	},

	resolveDlgTitle: function () {
		var vm = this.getViewModel(),
			mode = this.getView().getNewsDetailDialog().getMode(),
			modeTitle = mode === BC.utils.BehaviorUtils.modes.edit ? PSAFS.i18n.text.news.btn.EDITNEWS : PSAFS.i18n.text.news.btn.NEWSDETAIL;

		vm.set('modeTitle', ' - ' + modeTitle);
	},

	getAvailableUserRoles: function () {
		var me = this,
			vm = this.getViewModel(),
			dlg = this.getView().getNewsDetailDialog(),
			checkBoxGroup = me.lookupReference('userRolesGroup');

		BC.utils.RequestUtils
			.ajax({
				url: 'news/readAvailableUserRoleList.json',
				params: { mandantContext: vm.get('mandantContext') },
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				var data = result.data;
				if (result.success && data) {
					dlg.show();
					me.onAfterRender();
					var allowedUserRoleList = me.getViewModel().get('newsDetailRecord.allowedUserRoleList') || [];

					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						checkBoxGroup.removeAll(true);
						data.forEach(function (role) {
							var checked = allowedUserRoleList.filter(function (selectedRole) {
								return selectedRole.id === role.id
							}).length === 1;

							checkBoxGroup.add({
								boxLabel: role.text,
								name: role.id,
								isFormField: false,
								checked: checked,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
							})
						});
					});

					dlg.refreshMode();
				}
			})
			.done();
	},

	showDetailDlg: function (mode) {
		var me = this,
			vm = this.getViewModel(),
			recordId = vm.get('selectedNewsRecord.newsId'),
			dlg = this.getView().getNewsDetailDialog(),
			params = { newsId: recordId };

		this.lookupReference('date_from').setValue(null);
		this.lookupReference('date_to').setValue(null);
		dlg.getForm().reset();

		dlg.setMode(mode);
		dlg.setLoading(true);
		this.resolveDlgTitle();

		var url = mode === BC.utils.BehaviorUtils.modes.create ? 'news/readNewNewsTemplate.json' : 'news/readNewsDetail.json';

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: params,
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/** @type {PSAFS.news.NewsDetailOTO} */
				var data = result.data;
				if (result.success && data) {
					vm.set('newsDetailRecord', data);
					vm.set(PSAFS.modelGen.news.NewsDetailOTOModel.metadata.newsDeletionPermissionLevel.name, data.newsDeletionPermissionLevel);
					me.getAvailableUserRoles();
				}
				dlg.setLoading(false);
			})
			.done();
	},

	getParams: function (docId) {
		var params = this.getViewModel().get('newsDetailRecord');

		params.allowedUserRoleList = params.allowedUserRoleList || [];
		params.allowedUserRoleList = this.lookupReference('userRolesGroup').getChecked().map(function (role) {
			return role.name;
		}, 0);

		params.validSince = BC.utils.DateUtils.formatDate(params.validSince, BC.utils.ComponentConstants.dateFormat.dateTime);
		params.validUntil = BC.utils.DateUtils.formatDate(params.validUntil, BC.utils.ComponentConstants.dateFormat.dateTime);
		params.documentId = docId;
		params = BC.utils.RecordUtils.getByTOMetadata(params, PSAFS.modelGen.news.ChangedNewsITOModel.metadata);
		params['mandantContext'] = BC.User.mandantContext;

		return params
	},

	saveData: function (docId) {
		var me = this,
			vm = this.getViewModel(),
			params = this.getParams(docId),
			dlg = this.getView().getNewsDetailDialog();

		dlg.setLoading(true);

		var url = dlg.getMode() === BC.utils.BehaviorUtils.modes.create ? 'news/createNews.json' : 'news/updateNews.json';

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: params,
				method: 'POST',
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					var newId = result.data ? result.data.id : params.newsId;
					if (newId) {
						me.getViewModel().set('newsDetailRecord.newsId', newId);
						me.getViewModel().set('selectedNewsRecord.newsId', newId);
					}
					me.showDetailDlg(BC.utils.BehaviorUtils.modes.view);
				}

				dlg.setLoading(false);
			})
			.done();
	},

	onSave: function () {
		var me = this,
			view = me.getView(),
			dlg = this.getView().getNewsDetailDialog(),
			form = dlg.getForm(),
			fileUpload = view.lookupReference('newsFileUploadField'),
			fileFieldValue = fileUpload.getFileField().getValue();

		if (fileUpload.hasFileForUpload() && !Ext.isEmpty(fileFieldValue)) {
			form.submit({
				clientValidation: true,
				url: 'system/insertDocument.upmedia',
				success: function (form, result) {
					if (result.result.success) {
						fileUpload.setIdDocument(result.result.data.id);
						me.saveData(result.result.data.id);
					}
				}
			});
		} else {
			me.saveData();
		}
	},

	onDocumentClick: function (value) {
		var me = this;
		BC.utils.ResourceUtils.downloadDocument("system/readDocument.downmedia",
			{ "docId": value.id },
			true,
			null,
			{mandantContext: me.getViewModel().get('mandantContext')}
		);
	},

	onEdit: function (btn) {
		btn.up('psafsNewsDetailDialog').setMode(BC.utils.BehaviorUtils.modes.edit);
		this.resolveDlgTitle();
	},

	onCancel: function (btn) {
		var mode = btn.up('psafsNewsDetailDialog').getMode(),
			me = this;

		if (mode === BC.utils.BehaviorUtils.modes.edit) {
			BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
				function (choice) {
					if (choice === 'yes') {
						me.resolveDlgTitle();
						me.showDetailDlg(BC.utils.BehaviorUtils.modes.view);
					}
				}, {
					mandantContext: me.getViewModel().get('mandantContext')
				}
			);
		} else {
			btn.up('psafsNewsDetailDialog').hide();
			this.onRefresh();
		}
	},

	onDelete: function () {
		var me = this,
			dlg = this.getView().getNewsDetailDialog(),
			vm = this.getViewModel(),
			newsId = this.getViewModel().get('newsDetailRecord.newsId');

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, PSAFS.i18n.text.news.confirm.msg.DELETENEWS,
			function (choice) {
				if (choice === 'yes') {
					dlg.setLoading(true);
					BC.utils.RequestUtils
						.ajax({
							url: 'news/deleteNews.json',
							params: {
								newsId: newsId,
								mandantContext: vm.get('mandantContext')
							},
							context: {
								mandantContext: vm.get('mandantContext')
							}
						})
						.then(function (result) {
							if (result.success) {
								dlg.hide();
								me.onRefresh();
							}

							dlg.setLoading(false);
						})
						.done();
				}
			});
	},

	onAfterRender: function () {
		BC.utils.DateUtils.createDateFieldValidationDependency(this.lookupReference('date_from'), this.lookupReference('date_to'));
	}
});