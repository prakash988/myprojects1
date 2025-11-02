/**
 * Protocol Solicitation Detail Tab
 *
 * @author bretislav.kindl
 * @since 03.03.2023
 */
Ext.define('PSAFS.view.protocol.solicitation.ProtocolSolicitationDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsProtocolSolicitationDetailTab',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.BooleanIconDisplayField',
		'BC.component.form.DisplayField',
		'BC.component.form.FileUploadField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.NumberField',
		'BC.component.form.RadioGroup',
		'BC.component.form.TextArea',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.FilterNumberField',
		'BC.component.grid.GridPanel',
		'BC.component.grid.feature.RecordSummaryFeature',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.i18n',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.ComponentConstants',
		'BC.utils.NumberUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.grid.feature.RecordSummaryFeature',
		'PSAFS.i18n',
		'PSAFS.modelGen.common.BigDecimalCellValueOTOModel',
		'PSAFS.modelGen.common.IntegerCellValueOTOModel',
		'PSAFS.modelGen.customer.CustomerInfoOTOModel',
		'PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarModelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarModelItemOTOModel',
		'PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCommentDataOTOModel',
		'PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationDataOTOModel',
		'PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationProtocolInfoOTOModel',
		'PSAFS.view.protocol.solicitation.ProtocolSolicitationDetailTabController',
		'PSAFS.view.protocol.solicitation.ProtocolSolicitationDetailTabViewModel'
	],

	uses: [
		'PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarPoolCarCountCellValueOTOModel'
	],


	viewModel: { type: 'psafsProtocolSolicitationDetailTabViewModel' },
	controller: /*  */ 'psafsProtocolSolicitationDetailTabController',

	title: PSAFS.i18n.text.view.protocol.solicitation.PROTOCOLSOLICITATIONDETAILTAB,
	bind: {
		mode: '{tabMode}',
	},
	scrollable: true,

	modeHolder: true,

	listeners: {
		render: 'onRefresh'
	},

	bbar: [
		'->',
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			text: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.button.SAVESOLICITATION,
			bind: {
				permissionLevel: '{protocolSolicitationData.protocolSolicitationSubmittingPermissionLevel}'
			}
		}),
		PSAFS.component.Button.createButtonCancel({
			text: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.button.CANCELSOLICITATION,
			handler: 'onCancel'
		})
	],

	lazyItems: [{
		xtype: 'bcFormDialogWindow',
		lazyConfigName: 'addCommentDocumentDialog',
		width: 500,
		title: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.addCommentDocumentDialog.TITLE,

		closable: false,
		constrain: true,
		modal: true,
		autoForceMode: true,
		validateOnShow: true,
		resetOnShow: true,

		form: {
			xtype: 'bcFormPanel',
			margin: 0,
			padding: 0,
			width: 350,
			markEditableFields: true,
			trackResetOnLoad: true,
			bindToRecord: 'commentDocumentListNewRecord',
			// bbar: ['->', PSAFS.component.Button.createButtonOk({
			// 	handler: 'onAddNewDocumentAttachment', formBind: true, modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			// }), PSAFS.component.Button.createButtonClose({
			// 	handler: 'onCloseDialog', modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			// })],

			layout: {
				type: 'vbox', align: 'stretch'
			},
			items: [
				// 	{
				// 	xtype: 'bcKeyValueCombo',
				// 	fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.addDocumentDialog.FINANCIALAPPROVALDOCUMENTTYPEID,
				// 	name: 'financialApprovalDocumentType',
				// 	allowBlank: false,
				// 	forceSelection: true,
				// 	modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
				// 	defaultBindProperty: 'selection',
				// 	bind: {
				// 		store: '{financialApprovalDocumentTypeStore}'
				// 	}
				// },
				{
					xtype: 'bcFileUploadField',
					downloadAllowed: true,
					name: 'documentId',
					allowBlank: false,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
					fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.addDocumentDialog.DOCUMENTID,
				}]
		}
	}],

	dockedItems: [
		{
			dock: 'left',
			items: [
				{
					xtype: 'container',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					width: 380,
					margin: '2 16 0 10',
					items: [
						{
							xtype: 'fieldset',
							title: '<strong>' + PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.fieldset.client.TITLE + '</strong>',
							layout: {
								type: 'vbox'
							},
							items: [
								{
									xtype: 'bcFormPanel',
									bindToRecord: 'protocolSolicitationData.customerInfo',
									defaults: {
										xtype: 'bcDisplayField',
										labelWidth: 140
									},
									items: [
										{
											fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.fieldset.client.customerCode.LABEL,
											metadata: PSAFS.modelGen.customer.CustomerInfoOTOModel.metadata.customerCode,
											fieldStyle: 'font-weight: bold;'
										},
										{
											fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.fieldset.client.customerNationalIdent.LABEL,
											metadata: PSAFS.modelGen.customer.CustomerInfoOTOModel.metadata.customerNationalIdent,
											fieldStyle: 'font-weight: bold;'
										},
										{
											fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.fieldset.client.customerLegalName.LABEL,
											metadata: PSAFS.modelGen.customer.CustomerInfoOTOModel.metadata.customerLegalName
										},
										{
											fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.fieldset.client.streetAndNumber.LABEL,
											metadata: PSAFS.modelGen.customer.CustomerInfoOTOModel.metadata.streetAndNumber
										},
										{
											fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.fieldset.client.zipAndCity.LABEL,
											metadata: PSAFS.modelGen.customer.CustomerInfoOTOModel.metadata.zipAndCity
										}
									]
								}
							]
						},
						{
							xtype: 'fieldset',
							title: '<strong>' + PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.fieldset.selectProtocol.TITLE + '</strong>',
							layout: {
								type: 'vbox'
							},
							items: [
								{
									xtype: 'bcFormPanel',
									bindToRecord: 'protocolSolicitationData',
									reference: 'protocolSolicitationInfoForm',
									defaults: {
										labelWidth: 140,
										labelAlign: 'top',
									},
									items: [
										{
											xtype: 'bcKeyValueCombo',
											fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.fieldset.selectProtocol.protocolType.LABEL,
											metadata: PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationDataOTOModel.metadata.protocolType,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											hidden: true,
											width: 250,
											forceSelection: true,
											bind: {
												behavior: '{protocolTypeBehavior}',
												store: '{protocolTypeStore}',
												selection: '{selectedProtocolType}'
											},
											listeners: {
												change: 'onProtocolTypeChange'
											}
										},

										{
											xtype: 'bcKeyValueCombo',
											fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.fieldset.selectProtocol.protocolType.LABEL,
											metadata: PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationDataOTOModel.metadata.scoringGroup,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											hidden: true,
											width: 250,
											forceSelection: true,
											bind: {
												behavior: '{scoringGroupBehavior}',
												store: '{scoringGroupStore}',
												selection: '{selectedScoringGroup}'

											},
											listeners: {
												change: 'onScoringGroupChange'
											}
										},
										{
											xtype: 'bcKeyValueCombo',
											fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.fieldset.selectProtocol.promoCode.LABEL,
											metadata: PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationDataOTOModel.metadata.promoCode,
											allowBlank: false,
											hidden: true,
											queryCaching: false,
											width: 160,
											bind: {
												store: '{promoCodeStore}',
												selection: '{selectedPromoCode}',
												behavior: '{promoCodeBehavior}'
											},
											listeners: {
												change: 'onPromoCodeChange'
											}
										},

									]
								}
							]
						},
						{
							xtype: 'container',
							layout: {
								type: 'vbox'
							},
							items: [
								{
									xtype: 'bcFormPanel',
									bindToRecord: 'protocolSolicitationData.protocolInfo',
									defaults: {
										labelWidth: 180,
										// modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll
									},
									items: [
										{
											xtype: 'bcBooleanIconDisplayField',
											fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.fieldset.protocolInfo.protocolCode.LABEL,
											metadata: PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationProtocolInfoOTOModel.metadata.protocolId,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
											trueCls: 'fa fa-check green',
											falseCls: 'fa fa-minus',
											nullCls: 'fa fa-minus',
										},
										{
											xtype: 'bcDisplayField',
											fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.fieldset.protocolInfo.valid.LABEL,
											metadata: PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationProtocolInfoOTOModel.metadata.validSince,
											hidden: true,
											bind: {
												behavior: '{protocolInfoBehavior}'
											},
											renderer: 'validDateValueRenderer'
										},
										{
											xtype: 'bcDisplayField',
											fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.fieldset.protocolInfo.promoCodes.LABEL,
											metadata: PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationProtocolInfoOTOModel.metadata.promoCodes,
											hidden: true,
											bind: {
												behavior: '{protocolInfoBehavior}'
											}
										}
									]
								}
							]
						}
					]
				},
			]
		}
	],

	items: [

		{
			xtype: 'container',
			reference: 'rightContainer',
			layout: {
				type: 'vbox',
				align: 'stretch',
				padding: '6 12 0 0'
			},
			minWidth: 800,
			scrollable: true,
			items: [
				{
					xtype: 'bcGridPanel',
					reference: 'carPoolGrid',
					title: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.panel.carPool.TITLE,
					collapsible: true,
					collapseFirst: true,
					border: 1,
					cls: 'solicitation',
					sortable: false,
					sortableColumns: false,
					enableColumnMove: false,
					enableColumnResize: false,
					bind: {
						store: '{carPoolGridStore}'
					},
					selModel: {
						selType: 'cellmodel'
					},

					plugins: [{
						ptype: 'bcCellEditingPlugin',
						clicksToEdit: 1,

						listeners: {
							beforeedit: 'onBeforeCarPoolCellEdit',
							edit: 'onCarPoolCellEdit',
							validateedit: 'onCarPoolCellEditValidate'
						},
						/**
						 * @inheritDoc
						 */
						getObjectRecordValue: function (recordValue, editorValue) {
							recordValue[PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarPoolCarCountCellValueOTOModel.metadata.value.name] = editorValue;
							return recordValue;
						},


					}],
					maxHeight: 300,
					scrollable: true,
					margin: '5 0 0 0',
					tbar: [
						{
							xtype: 'bcRadioGroup',
							reference: 'rgCarPoolType',
							metadata: 'protocolSolicitationData.carPoolData.carPoolType',
							dataPropertyName: BC.modelGen.KeyValueOTOModel.metadata.id.name,
							defaultBindProperty: null,

							bind: {
								permissionLevel: '{protocolSolicitationData.carPoolData.protocolSolicitationCarPoolModificationPermissionLevel}',
								value: '{protocolSolicitationData.carPoolData.carPoolType}',
							},
							listeners: {
								change: 'onCarPoolTypeChanged'
							}
						},
						'->',
						{
							xtype: 'button',
							text: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.carpool.button.RESET,
							disabled: true,
							bind: {
								behavior: '{resetButtonBehavior}'
							},
							handler: 'onCarPoolReset',
							formLine: true
						}

					],
					bbar: [
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.carpool.CARS_TOTAL,
							labelStyle: 'text-transform: none',
							labelWidth: 180,
							width: 250,
							bind: {
								value: '{protocolSolicitationData.carPoolData.totalCarCount}'
							}
						},
						'->',
						{
							xtype: 'button',

							text: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.panel.carPool.button.commit.TEXT,
							bind: {
								permissionLevel: '{protocolSolicitationData.protocolSolicitationCarPoolApplyingPermissionLevel}'
							},
							handler: 'onCommitCarPoolBtn',
							formLine: true
						}
					]
				},
				{
					xtype: 'box',
					height: 16,
					margin: '20 0 20 0',
					style: {
						color: 'red'
					},
					bind: {
						html: '{carModelTitle}'
					}
				},
				{
					xtype: 'bcBrowseGridPanel',
					title: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.panel.modelDiscounts.TITLE,
					gridConfig: 'later',
					collapsible: true,
					collapseFirst: true,
					sortable: false,
					sortableColumns: false,
					enableColumnMove: false,
					rowNumbererConfig: null,
					border: 1,
					cls: 'solicitation',
					bind: {
						store: '{carModelGridStore}',
						gridConfig: '{modelDiscountGridConfig}',
						selection: '{modelDiscountSelectedRecord}'
					},
					maxHeight: 400,
					scrollable: true,
					plugins: [{
						ptype: 'bcCellEditingPlugin',
						clicksToEdit: 1,
						getObjectRecordValue: function (recordValue, editorValue) {
							recordValue[PSAFS.modelGen.common.IntegerCellValueOTOModel.metadata.value.name] = editorValue;
							return recordValue;
						},
						beforeEdit: function (field) {
							field.value = field.originalValue.value;
						},
						listeners: {
							beforeedit: 'onBeforeModelCellEdit',
							edit: 'onModelCellEdit'
						}
					}],

					// features: [{
					// 	//TO DO Remove this class permanently when project's dependency lib.Sencha.bc.common will have been updated up 7.2.5+ version
					// 	ftype: 'psafsRecordSummaryFeature',
					// 	listeners: {
					// 		summaryclick: function (view, cell, colIdx, record, row, rowIdx, e) {
					// 			//let a = this;
					// 			// alert('summaryclick');
					// 			// this.grid.plugins[3].onCellClick(this.grid.getView(), cell, colIdx, record, row, rowIdx, e);
					//
					// 		}
					// 	},
					// }],

					//fit: 1,
					exportConfig: {
						permissionFieldName: PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarModelBrowseViewOTOModel.metadata.protocolSolicitationCarModelListExportPermissionLevel.name
					},
					columns: function () {
						const metaData = PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarModelItemOTOModel.metadata,
							getCol = BC.utils.ClassicGridUtils.getColumnByType;

						return [
							getCol({
								text: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.column.SORTORDER,
								tooltip: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.column.SORTORDER_TOOLTIP,
								metadata: metaData.sortOrder,
								cellTooltip: true,

							}),
							getCol({
								text: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.modelDiscountGrid.column.CARMODELNAME,
								tooltip: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.modelDiscountGrid.column.tooltip.CARMODELNAME,
								metadata: metaData.carModelName,
								renderer: 'carModelNameRenderer',
								cellTooltip: true,
								flex: 1,
								summaryType: 'record',
								summaryRenderer: function (value) {
									return value;
								}
							}),
							getCol({
								text: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.modelDiscountGrid.column.CURRENTCARCOUNT,
								tooltip: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.modelDiscountGrid.column.tooltip.CURRENTCARCOUNT,
								metadata: metaData.currentCarCount,
								cellTooltip: true,
								filter: {
									allowDecimals: false,
									allowExponential: false
								},
								summaryType: 'record',
								summaryRenderer: function (value) {
									return value;
								}
							}),
							getCol({
								text: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.modelDiscountGrid.column.CURRENTDISCOUNT,
								tooltip: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.modelDiscountGrid.column.tooltip.CURRENTDISCOUNT,
								metadata: metaData.currentDiscount,
								format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT,
								renderer: 'carModelDiscountRenderer',
								cellTooltip: true,
								summaryType: 'record',
								summaryRenderer: function (value) {
									return value;
								}
							}),
							getCol({
								text: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.modelDiscountGrid.column.REQUESTEDCARCOUNT,
								tooltip: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.modelDiscountGrid.column.tooltip.REQUESTEDCARCOUNT,
								metadata: metaData.requestedCarCount,
								renderer: 'onRequestedCarCountRenderer',
								align: 'center',
								editor: {
									xtype: "bcNumberField",
									fieldStyle: 'text-align:center;',
									allowDecimals: false,
									allowExponential: false,
									listeners: {
										specialkey: function (field, e) {
											if (e.getKey() === 9) {//check for tab key
												e.stopEvent();
												return false;
											}
											return true;
										}
									}
								},
								filter: {
									xtype: 'bcFilterNumberField',
									allowDecimals: false,
									allowExponential: false,
									filterValueIndex: PSAFS.modelGen.common.IntegerCellValueOTOModel.metadata.value.name,
									dataType: BC.utils.ComponentConstants.dataTypes.Integer
								},
								cellTooltip: true,
								summaryType: 'record',
								summaryRenderer: 'onOtherCarRequestedCarCountRenderer',
							}),
							getCol({
								text: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.modelDiscountGrid.column.REQUESTEDDISCOUNT,
								tooltip: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.modelDiscountGrid.column.tooltip.REQUESTEDDISCOUNT,
								metadata: metaData.requestedDiscount,
								renderer: 'carModelRequestedDiscountRenderer',
								align: 'center',
								editor: {
									xtype: "bcNumberField",
									fieldStyle: 'text-align:center;',
									listeners: {
										specialkey: function (field, e) {
											if (e.getKey() === 9) {//check for tab key
												e.stopEvent();
												return false;
											}
											return true;
										}
									}
								},
								filter: {
									xtype: 'bcFilterNumberField',
									allowDecimals: true,
									filterValueIndex: PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.value.name,
									dataType: BC.utils.ComponentConstants.dataTypes.BigDecimal
								},
								cellTooltip: true,
								summaryType: 'record',
								summaryRenderer: 'carModelRequestedDiscountRenderer'
							}),
							getCol({
								text: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.modelDiscountGrid.column.CARMODELCOMMENT,
								tooltip: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.modelDiscountGrid.column.tooltip.CARMODELCOMMENT,
								metadata: metaData.carModelComment,
								cellTooltip: true,
								renderer: 'onCarModelCommentRenderer',
								flex: 1,
								editor: {
									xtype: "bcTextArea"
								},
								summaryType: 'record',
								summaryRenderer: 'onCarModelCommentRenderer'
							})
						]
					},
					bbar: [
						'->',
						{
							xtype: 'button',
							text: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.carModel.button.APPLY,
							bind: {
								permissionLevel: '{protocolSolicitationData.protocolSolicitationCarModelApplyingPermissionLevel}'
							},
							handler: 'onCarModelCommit',
							formLine: true
						}
					]
				},
				{ xtype: 'box', height: 16 },
				{
					xtype: 'bcFormPanel',
					title: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.panel.comment.TITLE,
					bindToRecord: 'protocolSolicitationData.commentData',
					reference: 'commentDataForm',
					collapsible: true,
					collapseFirst: true,
					//border: 1,
					style: 'border: 1px solid #ccccce',
					cls: 'solicitation',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					items: [
						{
							xtype: 'bcTextArea',
							metadata: PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCommentDataOTOModel.metadata.comment,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							flex: 1,
							margin: '0 10 0 0'
						},
						{
							xtype: 'fieldset',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							width: 400,
							scrollable: 'y',
							margin: '0 0 0 0',
							//style: 'top: 2px',
							reference: PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCommentDataOTOModel.metadata.documentList.name,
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
					]
				}
			]
		},

	]
});