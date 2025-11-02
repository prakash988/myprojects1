/**
 * Customer Report Dialog View
 *
 * @author bretislav.kindl
 * @since 31.05.2021
 */
Ext.define('PSAFS.view.customer.report.CustomerReportDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerReportDialog',

	requires: [
		'BC.component.form.ComboBox',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextArea',
		'BC.component.grid.GridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'Ext.container.Container',
		'Ext.form.CheckboxGroup',
		'Ext.grid.column.Date',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel',
		'PSAFS.view.customer.report.CustomerReportDialogController',
		'PSAFS.view.customer.report.CustomerReportDialogModel'
	],


	viewModel: { type: 'psafsCustomerReportDialogModel' },
	controller: /*  */ 'psafsCustomerReportDialogController',

	width: 1000,
	closable: false,
	modal: true,
	resetOnShow: false,

	title: PSAFS.i18n.text.customer.report.CustomerReportDialog.TITLE,

	autoMaxHeight: true,
	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'reportData',
		markEditableFields: true,
		trackResetOnLoad: false,
		scrollable: 'y',
		buttons: [
			PSAFS.component.Button.createButtonPdf({
				handler: 'onCreatePdf',
				text: PSAFS.i18n.text.customer.report.CustomerReportDialog.button.label.GENERATE_PDF,
				behavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
				bind: {
					behavior: '{customerReportGenerationBehaviour}'
				}
			}),
			PSAFS.component.Button.createButtonDownload({
				handler: 'onCreateDownload',
				text: PSAFS.i18n.text.customer.report.CustomerReportDialog.button.label.DOWNLOAD,
				behavior: BC.utils.BehaviorUtils.behaviors.HIDDEN,
				bind: {
					behavior: '{customerLeaserProtocolCarModelVersionReportBehaviour}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancel',
				behavior: BC.utils.BehaviorUtils.behaviors.ENABLED
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		items: [
			{
				xtype: 'bcComboBox',
				fieldLabel: PSAFS.i18n.text.customer.report.CustomerReportDialog.CUSTOMERLEASER,
				labelWidth: 95,
				editable: false,
				forceSelection: true,
				metadata: PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.customerLeaser.name,
				permissionLevel: PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.customerLeaserFieldPermissionLevel.name,
				queryCaching: false,
				listeners: {
					select: 'onCustomerLeaserChange'
				},
				bind: {
					store: '{customerReportLeaserStore}',
					selection: '{leaserLegalNameDialogSelect}',
				}
			},
			{
				xtype: 'container',
				hidden: true,
				bind: {
					hidden: '{customerReportDialogContainerHidden}'
				},
				items: [
					{
						xtype: 'container',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						items: [
							{
								xtype: 'checkboxgroup',
								layout: {
									type: 'vbox',
									align: 'stretch'
								},
								reference: 'reportPartListCheckBoxGroup',
							},
							{
								xtype: 'bcKeyValueCombo',
								fieldLabel: PSAFS.i18n.text.view.customer.report.CUSTOMERREPORTDIALOG,
								metadata: PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.language,
								queryMode: 'local',
								bind: {
									store: '{languageListStore}'
								},
								labelAlign: 'top',
								allowBlank: false,
								editable: false,
								forceSelection: true,
								labelWidth: 180,
								fieldWidth: 400
							},
							{
								xtype: 'bcTextArea',
								labelAlign: 'top',
								labelStyle: 'vertical-align: top; padding-top: 10px',
								padding: '5 0 10 0',
								fieldLabel: PSAFS.i18n.text.customer.reportDialog.form.label.COMMENT,
								metadata: PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.comment
							}
						]
					},
					{
						xtype: 'bcGridPanel',
						bind: {
							store: '{reportDocumentListStore}'
						},
						padding: '10 0 0 0',
						height: 200,
						sortable: false,
						sortableColumns: false,
						enableColumnMove: false,
						enableColumnResize: false,
						border: true,
						metadata: PSAFS.modelGen.customer.report.CustomerReportDetailOTOModel.metadata.customerReportDocumentList,
						listeners: {
							itemdblclick: 'onReportDocumentClick'
						},
						columns: [
							{
								xtype: 'datecolumn',
								format: BC.utils.DateUtils.formats.DATE_TIME,
								text: PSAFS.i18n.text.customer.reportDialog.form.grid.column.label.CREATEDAT,
								tooltip: PSAFS.i18n.text.customer.reportDialog.form.grid.column.label.CREATEDAT,
								dataIndex: 'createdAt',
								cellTooltip: true,
								width: 150,
							},
							{
								text: PSAFS.i18n.text.customer.reportDialog.form.grid.column.label.CREATEDBYUSERNAME,
								tooltip: PSAFS.i18n.text.customer.reportDialog.form.grid.column.label.CREATEDBYUSERNAME,
								dataIndex: 'createdByUserName',
								cellTooltip: true,
								width: 150,
							},
							{
								text: PSAFS.i18n.text.customer.reportDialog.form.grid.column.label.CUSTOMERREPORTPARTCODES,
								tooltip: PSAFS.i18n.text.customer.reportDialog.form.grid.column.label.CUSTOMERREPORTPARTCODES,
								dataIndex: 'customerReportPartCodes',
								cellTooltip: true,
								width: 130,
							},
							{
								text: PSAFS.i18n.text.customer.reportDialog.form.grid.column.label.DESCRIPTION,
								tooltip: PSAFS.i18n.text.customer.reportDialog.form.grid.column.label.DESCRIPTION,
								dataIndex: 'description',
								cellTooltip: true,
								width: 150,
							},
							{
								text: PSAFS.i18n.text.customer.reportDialog.form.grid.column.label.COMMENT,
								tooltip: PSAFS.i18n.text.customer.reportDialog.form.grid.column.label.COMMENT,
								dataIndex: 'comment',
								cellTooltip: true,
								width: 150,
							},
						]
					}
				]
			}
		]
	}
});