/**
 * Financial Approval Request Detail Dialog
 *
 * @author bretislav.kindl
 * @since 08.06.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.request.detail.FinancialApprovalRequestDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsFinancialApprovalRequestDetailDialog',

	requires: [
		'BC.component.form.ComboBox',
		'BC.component.form.DisplayField',
		'BC.component.form.FileUploadField',
		'BC.component.form.TagField',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestDetailOTOModel',
		'PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestMessageITOModel',
		'PSAFS.view.finance.approval.detail.request.detail.FinancialApprovalRequestDetailDialogController',
		'PSAFS.view.finance.approval.detail.request.detail.FinancialApprovalRequestDetailDialogModel'
	],

	/**
	 * @event datachanged
	 */

	viewModel: {
		type: 'psafsFinancialApprovalRequestDetailDialogModel'
	},

	controller: 'psafsFinancialApprovalRequestDetailDialogController',

	title: PSAFS.i18n.text.view.finance.approval.detail.request.detail.FinancialApprovalRequestDetailDialog.TITLE,

	modal: true,
	maxWidth: 1300,
	minWidth: 800,

	minHeight: 100,

	autoWidth: true,
	autoHeight: true,

	closable: false,
	modeHolder: true,


	bind: {
		mode: '{dialogMode}'
	},

	listeners: {
		render: 'onRefresh'
	},

	form: {
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		scrollable: true,
		defaults: {
			labelWidth: 170,
		},
		bbar: [
			PSAFS.component.Button.createButtonSave({
				handler: 'onSaveNewRequest',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForCreateOnly
			}),
			'->',
			PSAFS.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: null
			})
		],
		bindToRecord: 'financialApprovalRequestDialogData',

		items: [
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.request.detail.FinancialApprovalRequestDetailDialog.header.SUBJECT,
				metadata: PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestDetailOTOModel.metadata.subject,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.editableForCreateOnly
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.request.detail.FinancialApprovalRequestDetailDialog.header.CREATEDBYUSERNAME,
				metadata: PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestDetailOTOModel.metadata.createdByUserName,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll
			},
			{
				xtype: 'bcTagField',
				fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.request.detail.FinancialApprovalRequestDetailDialog.header.FINANCIALAPPROVALAUTHORIZATIONGROUPLIST,
				name: PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestDetailOTOModel.metadata.financialApprovalAuthorizationGroupList.name,
				allowBlank: false,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.editableForCreateOnly,
				tagField: {
					queryMode: 'remote',
					bind: {
						store: '{financialApprovalAuthorizationGroupListStore}',
					}
				},
				listeners: {
					afterrender: function (field) {
						field.updateBehavior(BC.utils.BehaviorUtils.behaviors.READ_ONLY);
					}
				},
				selectOnFocus: false,
				required: false,
				forceSelection: false
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.request.detail.FinancialApprovalRequestDetailDialog.header.CREATEDAT,
				metadata: PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestDetailOTOModel.metadata.createdAt,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll
			},
			{
				xtype: 'bcComboBox',
				fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.request.detail.FinancialApprovalRequestDetailDialog.header.FINANCIALAPPROVALREQUESTTYPE,
				editable: false,
				forceSelection: true,
				metadata: PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestDetailOTOModel.metadata.financialApprovalRequestType,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.editableForCreateOnly,
				queryCaching: false,
				padding: '0 0 10 0',
				bind: {
					store: '{availableFinancialApprovalRequestTypeStore}',
					selection: '{availableFinancialApprovalRequestTypeSelect}',
				}
			},
			{
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				scrollable: 'y',
				padding: '4 0',
				style: 'border-bottom: 1px solid black; border-top: 1px solid black;',
				reference: 'financialApprovalOldMessagesContainer',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForCreateOnly
			},
			{
				xtype: 'bcFormPanel',
				bindToRecord: 'newMessageData',
				padding: '10 0 0 0',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				style: 'background-color: #ccc',
				bind: {
					modeBehavior: '{newMessageDataModeBehaviour}'
				},
				layout: {
					type: 'hbox',
					align: 'stretch'
				},

				items: [
					{
						xtype: 'bcTextArea',
						flex: 1,
						grow: true,
						growMax: 400,
						growMin: 20,
						padding: '0 10 0 0',
						metadata: PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestMessageITOModel.metadata.message,
						style: 'top: 0px'
					},
					{
						xtype: 'fieldset',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						width: 400,
						scrollable: 'y',
						margin: '2 10 0 0',
						style: 'top: 2px',
						name: PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestMessageITOModel.metadata.documentIdList.name,
						reference: PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestMessageITOModel.metadata.documentIdList.name + '_fieldset',
						items: [
							{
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
							}
						]
					},
					{
						xtype: 'container',
						margin: '2 0 0 0 ',
						items: [
							PSAFS.component.Button.createButtonSave({
								handler: 'onPostNewMessage',
								text: PSAFS.i18n.text.view.finance.approval.detail.request.detail.FinancialApprovalRequestDetailDialog.newMessage.button.POST,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly,
								formBind: true
							})
						]
					}
				]
			}
		]
	}
});