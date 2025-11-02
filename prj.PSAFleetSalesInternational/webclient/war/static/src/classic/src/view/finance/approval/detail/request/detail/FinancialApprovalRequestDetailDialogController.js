/**
 * Financial Approval Request Detail Dialog Controller
 *
 * @author bretislav.kindl
 * @since 08.06.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.request.detail.FinancialApprovalRequestDetailDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsFinancialApprovalRequestDetailDialogController',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FileUploadField',
		'BC.component.form.TextArea',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.RecordUtils',
		'BC.utils.ResourceUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestMessageITOModel',
		'PSAFS.modelGen.finance.approval.request.NewFinancialApprovalRequestITOModel'
	],

	uses: [
		'BC.utils.DateUtils'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			mode = vm.get('dialogMode'),
			financialApprovalOldMessagesContainer = v.lookupReference('financialApprovalOldMessagesContainer'),
			url = mode === BC.utils.BehaviorUtils.modes.create ? 'finance/readFinancialApprovalRequestDetailForNew.json' : 'finance/readFinancialApprovalRequestDetail.json';

		let params;
		if (mode === BC.utils.BehaviorUtils.modes.create) {
			params = {
				financialApprovalId: vm.get('financialApprovalId')
			};
		} else {
			params = {
				financialApprovalRequestId: vm.get('financialApprovalRequestId')
			};
		}

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					/**
					 * @type {PSAFS.finance.approval.request.FinancialApprovalRequestDetailOTO} data
					 */
					const data = result.data;

					if (result.success && data) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							vm.set('financialApprovalRequestDialogData', data);
							vm.set('newMessageData', {});
							if (mode !== BC.utils.BehaviorUtils.modes.create && BC.utils.BehaviorUtils.isEnabled(data.financialApprovalRequestMessageCreationPermissionLevel)) {
								vm.set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
							}
							me.resetDocumentIdListFieldset();
							me.generateOldMessages(financialApprovalOldMessagesContainer, data.financialApprovalRequestMessageList);
						});
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onDocumentClick: function (value) {
		BC.utils.ResourceUtils.downloadFile("system/readDocument.downmedia",
			{ "docId": value.id },
			true
		);
	},

	/**
	 * @type {PSAFS.finance.approval.request.FinancialApprovalRequestMessageOTO} message
	 */
	generateOldMessage: function (message) {
		let documentList = [];
		message.documentList.forEach((document) => {
			documentList.push({
				xtype: 'bcFileUploadField',
				downloadAllowed: true,
				defaultBindProperty: null,
				editable: false,
				value: document,
				listeners: {
					afterrender: function (cmp) {
						cmp.setValue(document);
					}
				},
				fileField: {
					defaultBindProperty: null,
					emptyText: BC.i18n.text.common.msg.attachDocument.TEXT,
				},
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll
			})
		});

		return {
			xtype: 'container',
			style: 'border-bottom: 1px solid lightgray; background-color: #f2f2f2; ',
			margin: '2 0',
			padding: '0 0 4 0',
			items: [
				{
					xtype: 'container',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					items: [
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.request.detail.FinancialApprovalRequestDetailDialogController.message.CREATEDBYUSERNAME,
							fieldStyle: 'font-weight: bold;',
							hideLabel: true,
							value: message.createdByUserName
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.request.detail.FinancialApprovalRequestDetailDialogController.message.CREATEDAT,
							format: BC.utils.DateUtils.formats.DATE_TIME_WITHOUT_SECONDS,
							hideLabel: true,
							value: message.createdAt
						},
					]
				},
				{
					xtype: 'container',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					items: [
						{
							xtype: 'bcTextArea',
							defaultBindProperty: null,
							editable: false,
							padding: '0 10 0 10',
							grow: true,
							growMax: 400,
							growAppend: '',
							minHeight: 26,
							flex: 1,
							value: message.message
						},
						{
							xtype: 'fieldset',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							style: 'top: 2px',
							margin: '2 10 0 0',
							scrollable: 'y',
							width: 400,
							hidden: Ext.isEmpty(documentList),
							items: documentList
						}
					]
				}
			]
		};
	},

	/**
	 * @param {object} oldMessageContainer
	 * @param {PSAFS.finance.approval.request.FinancialApprovalRequestMessageOTO[]} messages
	 */
	generateOldMessages: function (oldMessageContainer, messages) {
		const me = this;
		let oldMessages = [];

		if (!Ext.isEmpty(messages) && messages.hasOwnProperty('length') && messages.length > 0) {
			messages.forEach((message) => {
				oldMessages.push(me.generateOldMessage(message));
			});
		}
		oldMessageContainer.removeAll();
		oldMessageContainer.add(oldMessages);
	},

	resetDocumentIdListFieldset: function () {
		const me = this,
			v = me.getView(),
			fieldset = v.lookupReference(PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestMessageITOModel.metadata.documentIdList.name + '_fieldset');
		fieldset.removeAll();
		fieldset.add({
			xtype: 'bcFileUploadField',
			downloadAllowed: true,
			instantUpload: true,
			emptyText: true,
			required: false,
			listeners: {
				download: 'onDocumentClick'
			},
			fileField: {
				emptyText: BC.i18n.text.common.msg.attachDocument.TEXT,
				listeners: {
					change: 'onFileChange'
				}
			},
			removeButton: {
				listeners: {
					click: 'onRemoveBtnClick'
				}
			},
			metadata: { dataType: 'BCiKeyValueOTO', name: 'document' },
		});
	},

	onCloseDialog: function () {
		const me = this,
			v = me.getView();
		v.destroy();
	},

	createNewMessage: function (newMessageData) {
		let documentIdList = [];

		for (let key in newMessageData) {
			if (key.startsWith('document')) {
				documentIdList.push(newMessageData[key].id);
			}
		}

		return {
			message: newMessageData.message,
			documentIdList: documentIdList
		};
	},

	onPostNewMessage: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			newMessageData = vm.get('newMessageData');

		let params = me.createNewMessage(newMessageData);
		params.financialApprovalRequestId = vm.get('financialApprovalRequestId');

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'finance/createFinancialApprovalRequestMessage.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					const data = result.data;
					if (result.success && data) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							if (v.hasListener('datachanged')) {
								v.fireEvent('datachanged');
							}
							me.onRefresh();
						});
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	uniqueFileUploadFieldCounter: 0,

	onFileChange: function () {
		const me = this,
			v = me.getView(),
			fileUploadFiledFieldset = v.lookupReference(PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestMessageITOModel.metadata.documentIdList.name + '_fieldset');
		fileUploadFiledFieldset.add({
			xtype: 'bcFileUploadField',
			downloadAllowed: true,
			instantUpload: true,
			emptyText: true,
			required: false,
			listeners: {
				download: 'onDocumentClick'
			},
			fileField: {
				emptyText: BC.i18n.text.common.msg.attachDocument.TEXT,
				listeners: {
					change: 'onFileChange'
				}
			},
			removeButton: {
				listeners: {
					click: 'onRemoveBtnClick'
				}
			},
			metadata: { dataType: 'BCiKeyValueOTO', name: 'document_' + me.uniqueFileUploadFieldCounter }
		});
		me.uniqueFileUploadFieldCounter = me.uniqueFileUploadFieldCounter + 1;
	},

	onRemoveBtnClick: function (cmp) {
		const me = this,
			fileUploadField = cmp.up('bcFileUploadField');
		fileUploadField.destroy();
	},

	onSaveNewRequest: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			financialApprovalRequestDialogData = vm.get('financialApprovalRequestDialogData'),
			newMessageData = vm.get('newMessageData');

		v.setLoading();

		let params = BC.utils.RecordUtils.getByTOMetadata(financialApprovalRequestDialogData, PSAFS.modelGen.finance.approval.request.NewFinancialApprovalRequestITOModel.metadata);
		params.financialApprovalId = vm.get('financialApprovalId');
		params.financialApprovalRequestTypeId = vm.get('availableFinancialApprovalRequestTypeSelect').getId();
		if (financialApprovalRequestDialogData.hasOwnProperty('financialApprovalAuthorizationGroupList') &&
			!Ext.isEmpty(financialApprovalRequestDialogData.financialApprovalAuthorizationGroupList) &&
			financialApprovalRequestDialogData.financialApprovalAuthorizationGroupList.hasOwnProperty('length') &&
			financialApprovalRequestDialogData.financialApprovalAuthorizationGroupList.length > 0) {
			let financialApprovalAuthorizationGroupIdList = [];
			financialApprovalRequestDialogData.financialApprovalAuthorizationGroupList.forEach((item) => {
				financialApprovalAuthorizationGroupIdList.push(item.getId());
			});
			params.financialApprovalAuthorizationGroupIdList = financialApprovalAuthorizationGroupIdList;
		}
		params.financialApprovalRequestMessage = me.createNewMessage(newMessageData);

		BC.utils.RequestUtils
			.ajax({
				url: 'finance/createFinancialApprovalRequest.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					const data = result.data;
					if (result.success && data) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							if (v.hasListener('datachanged')) {
								v.fireEvent('datachanged');
							}
							if (!Ext.isEmpty(data) && data.hasOwnProperty('id')) {
								vm.set('financialApprovalRequestId', data.id);
								vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
							}
							me.onRefresh();
						});
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	}
});