/**
 * Protocol Request Car Model List Sub Tab
 *
 * @author bretislav.kindl
 * @since 01.11.2022
 */
Ext.define('PSAFS.view.protocol.detail.request.subTabs.carModelList.ProtocolRequestCarModelListSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsProtocolRequestCarModelListSubTab',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.FilterNumberField',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'BC.utils.NumberUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.grid.column.Action',
		'Ext.grid.column.Widget',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.util.Format',
		'PSAFS.ProtocolDiscountInconsistencyIconClassMap',
		'PSAFS.component.Button',
		'PSAFS.component.HeaderContainer',
		'PSAFS.component.grid.plugin.GridToolboxPlugin',
		'PSAFS.component.protocol.ManualAssignCarModelDialog',
		'PSAFS.component.protocol.ProtocolCarModelDialog',
		'PSAFS.component.protocol.SpecificAssignCarModelDialog',
		'PSAFS.i18n',
		'PSAFS.modelGen.common.IntegerCellValueOTOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestCarModelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestValidSinceDataOTOModel',
		'PSAFS.view.protocol.detail.request.dialog.DiscountLineDialog',
		'PSAFS.view.protocol.detail.request.subTabs.carModelList.ProtocolRequestCarModelListSubTabController',
		'PSAFS.view.protocol.detail.request.subTabs.carModelList.ProtocolRequestCarModelListSubTabModel'
	],


	viewModel: {
		type: 'psafsProtocolRequestCarModelListSubTabModel'
	},

	controller: 'psafsProtocolRequestCarModelListSubTabController',

	getProtocolCarModelDialog: function () {
		return {
			xtype: 'psafsProtocolCarModelDialog',
			listeners: {
				save: 'onProtocolCarModelDialogSave'
			}
		}
	},

	lazyItems: [
		{ xtype: "psafsDiscountLineDialog", lazyConfigName: 'discountLineDialog' },
		{
			xtype: 'psafsSpecificAssignCarModelDialog',
			lazyConfigName: 'specificAssignCarModelDialog',
			listeners: {
				save: 'onAssignCarModel'
			}
		},
		{
			xtype: 'psafsManualAssignCarModelDialog',
			lazyConfigName: 'manualAssignCarModelDialog',
			listeners: {
				save: 'onAssignCarModel'
			}
		},
	],

	config: {
		dataCorrection: null
	},

	updateDataCorrection: function (value) {
		this.lookupController().updateDataCorrection(value);
	},

	listeners: {
		render: 'onRefresh',
		// dialogdatachanged: 'onDialogDataChanged'
	},

	title: PSAFS.i18n.text.view.protocol.detail.request.subTabs.carModelList.ProtocolRequestCarModelListSubTab.TITLE,
	width: '100%',
	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	scrollable: true,

	items: [
		{
			xtype: 'psafsHeaderContainer',
			bindToRecord: 'validSinceData',
			width: '100%',
			height: 38,
			layout: {
				type: 'hbox',
			},
			defaults: {
				labelWidth: 160
			},
			items: [{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.REQUEST_VALID_FROM,
				metadata: PSAFS.modelGen.protocol.request.ProtocolRequestValidSinceDataOTOModel.metadata.validSince,
				editable: false,
				reference: 'validSinceDateField',
				bind: {
					minValue: '{validSinceData.minimalValidSince}',
					maxValue: '{validSinceData.maximalValidSince}',
					permissionLevel: '{validSinceData.protocolRequestValidSinceModificationPermissionLevel}'
				},
				listeners: {
					select: 'onValidSinceSelect'
				}
			},
				{
					xtype: 'bcDisplayField',
					fieldLabel: PSAFS.i18n.text.ORIGINALLY_REQUESTED_FOR,
					metadata: PSAFS.modelGen.protocol.request.ProtocolRequestValidSinceDataOTOModel.metadata.originalValidSince,
					margin: '0 0 0 30',
				}]
		},
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			cls: 'bc-cell-editing bc-mode-edit',
			padding: '0 8 0 8',
			border: true,
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonAddCarModel({
						handler: 'onCarModelAddClick',
						bind: {
							behavior: '{carModelCreateButtonModeBehavior}'
						}
					}),
					PSAFS.component.Button.createButtonAssignCarModel({
						handler: 'onAssignCarModelBtnClick',
						bind: {
							behavior: '{carModelAssignButtonModeBehavior}'
						}
					}),
					PSAFS.component.Button.createButtonAddingCarModelList({
						handler: 'onAddingCarModelListBtnClick',
						bind: {
							behavior: '{carModelListButtonModeBehavior}'
						}
					})
				],
				prependButtons: true
			},
			plugins: [
				{
					ptype: 'bcCellEditingPlugin',
					clicksToEdit: 1,
					listeners: {
						beforeedit: 'onBeforeCellEdit'
					}
				},
				{
					ptype: 'psafsGridToolboxPlugin',
					tools: [
						'-',  //toolbox-separator
						{
							xtype: 'button',
							text: PSAFS.i18n.text.view.protocol.detail.request.subTabs.carModelList.ProtocolRequestCarModelListSubTab.button.BULK_APPROVAL,
							iconCls: 'fa fa-check-square',
							hidden: true,
							bind: {
								permissionLevel: '{' + PSAFS.modelGen.protocol.request.ProtocolRequestCarModelBrowseViewOTOModel.metadata.protocolRequestCarModelBulkApprovalPermissionLevel.name + '}'
							},
							handler: 'onAcceptAllClick'
						},
						{
							xtype: 'button',
							text: PSAFS.i18n.text.view.protocol.detail.request.subTabs.carModelList.ProtocolRequestCarModelListSubTab.button.BULK_REJECT,
							iconCls: 'fa fa-times-square',
							hidden: true,
							bind: {
								permissionLevel: '{' + PSAFS.modelGen.protocol.request.ProtocolRequestCarModelBrowseViewOTOModel.metadata.protocolRequestCarModelBulkRejectionPermissionLevel.name + '}'
							},
							handler: 'onRejectAllClick'
						}
					]
				}
			],
			bind: {
				store: '{protocolRequestGridStore}',
				selection: '{selectedProtocolRequestRecord}',
				gridConfig: '{gridConfig}'
			},

			enableLocking: true,
			columns: function () {
				const getCol = BC.utils.ClassicGridUtils.getColumnByType,
					metaData = PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata;

				return [
					{
						xtype: 'widgetcolumn',
						formLine: true,
						width: 140,
						locked: true,
						widget: {
							xtype: 'container',
							bind: {
								hidden: '{!record}'  //This binding must be here otherwise button's binding will not work
							},
							items: [
								PSAFS.component.Button.createButton({
									iconCls: 'fa fa-pencil',
									tooltip: PSAFS.i18n.text.protocol.request.grid.button.tooltip.MODIFY_LINE,
									actionButtonName: 'requestModifyButton',
									formLine: true,
									margin: '0 5 0 0',
									listeners: {
										buffer: 1, // A small buffer is added so that record get added to the event
										click: 'onProtocolRequestCarModelModificationClick'
									},
									bind: {
										permissionLevel: '{record.protocolRequestCarModelModificationPermissionLevel}'
									}
								}),
								PSAFS.component.Button.createButton({
									iconCls: 'fa fa-retweet',
									tooltip: PSAFS.i18n.text.protocol.request.grid.button.tooltip.REPLACE_LINE,
									actionButtonName: 'requestReplaceButton',
									formLine: true,
									margin: '0 5 0 0',
									listeners: {
										buffer: 1,
										click: 'onProtocolRequestCarModelReplaceClick'
									},
									bind: {
										permissionLevel: '{record.carModelReplacingPermissionLevel}'
									}
								}),
								PSAFS.component.Button.createButton({
									iconCls: 'fa fa-edit',
									tooltip: PSAFS.i18n.text.protocol.request.grid.button.tooltip.MODIFY_CAR,
									actionButtonName: 'requestModifyCarModelButton',
									formLine: true,
									margin: '0 5 0 0',
									listeners: {
										buffer: 1,
										click: 'onProtocolModifyCarModelClick'
									},
									bind: {
										permissionLevel: '{record.carModelModificationPermissionLevel}'
									}
								}),
								PSAFS.component.Button.createButton({
									iconCls: 'fa fa-undo',
									tooltip: PSAFS.i18n.text.protocol.request.grid.button.tooltip.button.RESET_LINE,
									actionButtonName: 'requestResetButton',
									style: 'background-color: purple',
									formLine: true,
									listeners: {
										buffer: 1,
										click: 'onProtocolResetClick'
									},
									bind: {
										permissionLevel: '{record.protocolRequestCarModelResettingPermissionLevel}'
									}
								})
							]
						}
					},
					getCol({
						text: PSAFS.i18n.text.REQUEST_ID1,
						tooltip: PSAFS.i18n.text.REQUEST_ID1,
						metadata: metaData.protocolRequestCarModelCode,
						locked: true,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.MODEL_ID1,
						tooltip: PSAFS.i18n.text.MODEL_ID1,
						metadata: metaData.carModelCode,
						locked: true,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.MODEL,
						tooltip: PSAFS.i18n.text.MODEL,
						metadata: metaData.carModelName,
						locked: true,
						cellTooltip: true,
						renderer: function (val, meta, record) {
							const carModelWarning = record.get('carModelWarning');

							if (carModelWarning === true) {
								meta.tdCls = 'requestStatusRejectedRowCls'
							}

							return val;
						}
					}),
					{
						text: PSAFS.i18n.text.protocolDiscount.grid.column.INCONSISTENCY,
						height: 80,
						style: {
							'text-align': 'center'
						},
						columns: [
							getCol({
								text: PSAFS.i18n.text.protocolDiscount.grid.column.INCONSISTENCY_FS,
								metadata: metaData.isFleetSalesInconsistency,
								iconMapper: PSAFS.ProtocolDiscountInconsistencyIconClassMap,
								iconOnly: true,
								filter: {
									xtype: 'bcBooleanCombo',
									iconMapper: PSAFS.ProtocolDiscountInconsistencyIconClassMap,
									margin: '2 0 0 0'
								}
							}),
							getCol({
								text: PSAFS.i18n.text.protocolDiscount.grid.column.INCONSISTENCY_PF,
								metadata: metaData.isProfleetsInconsistency,
								iconMapper: PSAFS.ProtocolDiscountInconsistencyIconClassMap,
								iconOnly: true,
								filter: {
									xtype: 'bcBooleanCombo',
									iconMapper: PSAFS.ProtocolDiscountInconsistencyIconClassMap,
									margin: '2 0 0 0'
								}
							})
						]
					},
					getCol({
						text: PSAFS.i18n.text.CURRENT_DISCOUNT1,
						tooltip: PSAFS.i18n.text.CURRENT_DISCOUNT1,
						metadata: metaData.currentDiscount,
						cellTooltip: true,
						format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT,
						align: 'center'
					}),
					getCol({
						text: PSAFS.i18n.text.VALID_FROM,
						tooltip: PSAFS.i18n.text.VALID_FROM,
						metadata: metaData.validSince,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.VALID_TILL,
						tooltip: PSAFS.i18n.text.VALID_TILL,
						metadata: metaData.validUntil,
						cellTooltip: true,
						renderer: function (val, meta, record) {
							const validUntilWarning = record.get('validUntilWarning');

							if (validUntilWarning === true) {
								meta.tdCls = 'requestStatusRejectedRowCls'
							}

							return BC.utils.DateUtils.formatDate(val, BC.utils.DateUtils.formats.DATE_ONLY);
						}
					}),
					getCol({
						text: PSAFS.i18n.text.TRANSFORM_TYPE,
						tooltip: PSAFS.i18n.text.TRANSFORM_TYPE,
						metadata: metaData.transformType,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.NEW_VOLUME,
						tooltip: PSAFS.i18n.text.NEW_VOLUME,
						metadata: metaData.requestedCarCount,
						cellTooltip: true,
						renderer: function (val, meta, record) {
							const requestedCarCountWarning = record.get('requestedCarCountWarning');

							if (requestedCarCountWarning === true) {
								meta.tdCls = 'requestStatusRejectedRowCls'
							}

							return val;
						}
					}),
					getCol({
						text: PSAFS.i18n.text.NEW_DISCOUNT,
						tooltip: PSAFS.i18n.text.NEW_DISCOUNT,
						metadata: metaData.requestedDiscount,
						cellTooltip: true,
						format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT,
						align: 'center'
					}),
					getCol({
						text: PSAFS.i18n.text.ORIG__REQ__VOLUME,
						tooltip: PSAFS.i18n.text.ORIGINAL_REQUESTED_VOLUME,
						metadata: metaData.originalRequestedCarCount,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.ORIG__REQ__DISCOUNT,
						tooltip: PSAFS.i18n.text.ORIGINAL_REQUESTED_DISCOUNT,
						metadata: metaData.originalRequestedDiscount,
						cellTooltip: true,
						format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT,
						align: 'center'
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.request.requestSubTab.column.label.DISCOUNT_TYPE_NAME,
						metadata: metaData.requestedDiscountType,
						cellTooltip: true,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.protocol.DiscountType.systemName,
							addEmptyValue: true,
							listConfig: {
								minWidth: 120
							}
						},
						width: 120
					}),
					getCol({
						text: PSAFS.i18n.text.BASE_CONDITION1,
						tooltip: PSAFS.i18n.text.BASE_CONDITION1,
						metadata: metaData.defaultDiscount,
						cellTooltip: true,
						align: 'center',
						format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT,
						renderer: function (val, meta, record) {
							const defaultDiscountWarning = record.get('defaultDiscountWarning');

							if (defaultDiscountWarning === true) {
								meta.tdCls = 'requestStatusRejectedRowCls'
							}
							return meta.column.defaultRenderer(val);
						}
					}),
					{
						text: PSAFS.i18n.text.protocol.grid.column.REQUESTEDDEALERRESTMARGIN,
						height: 80,
						style: { 'text-align': 'center' },
						columns: [
							getCol({
								text: PSAFS.i18n.text.protocol.grid.column.requestedDealerRestMargin.PERCENT,
								tooltip: PSAFS.i18n.text.protocol.detail.request.ProtocolRequestSubTab.requestedDealerRestMargin.TOOLTIP,
								metadata: metaData.requestedDealerRestMargin,
								format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT,
								style: { 'text-align': 'center' },
								align: 'center',
								cellTooltip: true
							}),
							getCol({
								text: PSAFS.i18n.text.protocol.grid.column.requestedDealerRestMargin.AMOUNT,
								tooltip: PSAFS.i18n.text.protocol.detail.request.ProtocolRequestSubTab.requestedDealerRestMarginAmount.TOOLTIP,
								metadata: metaData.requestedDealerRestMarginAmount,
								style: { 'text-align': 'center' },
								align: 'center',
								renderer: 'priceRenderer',
								cellTooltip: true
							})
						]
					},
					{
						text: PSAFS.i18n.text.protocol.detail.request.ProtocolRequestSubTab.column.label.CARMODELOPTIONCOUNTDOUBLECOLUMN,
						height: 80,
						style: { 'text-align': 'center' },
						columns: [
							getCol({
								text: PSAFS.i18n.text.view.protocol.detail.discount.ProtocolRequestSubTab.column.CARMODELOPTIONCOUNT,
								tooltip: PSAFS.i18n.text.view.protocol.detail.discount.ProtocolRequestSubTab.column.carModelOptionCount.TOOLTIP,
								metadata: metaData.carModelOptionCount,
								renderer: 'carModelOptionCountRenderer',
								align: 'center',
								cellTooltip: true,
								style: { 'text-align': 'center' }
							}),
							getCol({
								text: PSAFS.i18n.text.view.protocol.detail.discount.ProtocolRequestSubTab.column.PROTOCOLCARMODELOPTIONCOUNT,
								tooltip: PSAFS.i18n.text.view.protocol.detail.discount.ProtocolRequestSubTab.column.protocolCarModelOptionCount.TOOLTIP,
								metadata: metaData.protocolRequestCarModelOptionCount,
								renderer: 'carModelOptionCountRenderer',
								align: 'center',
								cellTooltip: true,
								editor: {},
								style: { 'text-align': 'center' }
							})
						]
					},
					getCol({
							text: PSAFS.i18n.text.protocol.request.requestSubTab.column.label.ESTIMATED_RBCV_PER_CAR,
							tooltip: PSAFS.i18n.text.protocol.request.requestSubTab.column.label.ESTIMATED_RBCV_PER_CAR,
							metadata: metaData.estimatedRbcvPercentage,
							cellTooltip: true,
							align: 'center',
							style: 'text-align:left;',
							filter: {
								xtype: 'bcFilterNumberField',
								allowDecimals: true,
								filterValueIndex: PSAFS.modelGen.common.IntegerCellValueOTOModel.metadata.value.name,
								dataType: BC.utils.ComponentConstants.dataTypes.BigDecimal
							},
							renderer: function (value) {
								return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.INTEGER_PERCENT);
							}
						}
					),
					getCol({
						text: PSAFS.i18n.text.protocol.request.requestSubTab.column.label.ESTIMATED_RBCV_PERCENTAGE,
						tooltip: PSAFS.i18n.text.protocol.request.requestSubTab.column.label.ESTIMATED_RBCV_PERCENTAGE,
						metadata: metaData.estimatedRbcvPerCar,
						cellTooltip: true,
						align: 'center',
						style: 'text-align:left;',
						filter: {
							xtype: 'bcFilterNumberField',
							allowDecimals: true,
							filterValueIndex: PSAFS.modelGen.common.IntegerCellValueOTOModel.metadata.value.name,
							dataType: BC.utils.ComponentConstants.dataTypes.BigDecimal
						},
						renderer: function (value, a, row) {
							if (!Ext.isEmpty(row.data) && row.data.currencySymbol) {
								return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.INTEGER + ' ' + row.data.currencySymbol);
							} else {
								return value;
							}
						}
					}),
					{
						text: PSAFS.i18n.text.protocol.detail.request.ProtocolRequestSubTab.column.label.LCDV_VERSIONS,
						bind: {
							text: '{carModelVersionCountText}'
						},
						height: 80,
						style: { 'text-align': 'center' },
						columns: [
							getCol({
								text: PSAFS.i18n.text.protocol.detail.discount.ProtocolRequestSubTab.column.CARMODELVERSIONCOUNT,
								tooltip: PSAFS.i18n.text.protocol.detail.discount.ProtocolRequestSubTab.column.carModelVersionCount.TOOLTIP,
								metadata: metaData.carModelVersionCount,
								renderer: 'carModelVersionCountRenderer',
								align: 'center',
								cellTooltip: true, style: { 'text-align': 'center' }
							}),
							getCol({
								text: PSAFS.i18n.text.protocol.detail.discount.ProtocolRequestSubTab.column.PROTOCOLCARMODELVERSIONCOUNT,
								tooltip: PSAFS.i18n.text.protocol.detail.discount.ProtocolRequestSubTab.column.protocolCarModelVersionCount.TOOLTIP,
								metadata: metaData.protocolRequestCarModelVersionCount,
								renderer: 'carModelVersionCountRenderer',
								align: 'center',
								cellTooltip: true,
								editor: {},
								style: { 'text-align': 'center' }
							})
						]
					},
					{
						xtype: 'actioncolumn',
						menuText: PSAFS.i18n.text.protocol.detail.request.ProtocolRequestSubTab.PROFITABILITYSTUDYCARMODELEXISTS,
						text: PSAFS.i18n.text.protocol.detail.request.ProtocolRequestSubTab.PROFITABILITYSTUDYCARMODELEXISTS,
						dataIndex: metaData.profitabilityStudyCarModelExists.name,
						sortable: false,
						align: 'center',
						width: 160,
						items: [
							{
								tooltip: PSAFS.i18n.text.protocol.detail.discount.ProtocolDiscountSubTab.ProfitabilityStudyCarModelExists.BUTTON,
								handler: 'onProfitabilityStudyCarModelClick',
								isActionDisabled: function (view, rowIndex, colIndex, item, record) {
									if (record.get(metaData.profitabilityStudyCarModelExists.name) && BC.utils.BehaviorUtils.isEnabled(record.get(metaData.protocolRequestCarModelProfitabilityStudyDataViewingPermissionLevel.name))) {
										return false;
									}
									return true;
								},
								getClass: function (value, meta, rec) {
									if (value) {
										return 'fa fa-info-square';
									} else {
										return '';
									}
								}
							}]

					},


					getCol({
						text: PSAFS.i18n.text.COMMENT,
						tooltip: PSAFS.i18n.text.COMMENT,
						metadata: metaData.comment,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.STATUS,
						tooltip: PSAFS.i18n.text.STATUS,
						metadata: metaData.state,
						editor: {},
						/**
						 * @param {BC.KeyValueOTO | String} value
						 * @param {PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel} record
						 * @return {String}
						 */
						cellTooltipRenderer: function (value, record) {
							let r = Ext.isObject(value) ? value.text : value;
							if (BC.utils.BehaviorUtils.isEnabled(record.get(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata.protocolRequestCarModelStateSwitchingPermissionLevel.name))) {
								r += ' - ' + PSAFS.i18n.text.view.protocol.detail.request.subTabs.carModelList.ProtocolRequestCarModelListSubTab.tooltip.CLICK_TO_CHANGE_STATUS;
							}
							return r;
						},
						renderer: function (val, meta, record) {
							const state = record.get('state') ? record.get('state').id : null;

							if (PSAFS.EnumMetadata.protocol.ProtocolRequestCarModelState.constants.PENDING.name === state) {
								meta.tdCls = 'requestStatusPendingCls'
							} else if (PSAFS.EnumMetadata.protocol.ProtocolRequestCarModelState.constants.ACCEPTED.name === state) {
								meta.tdCls = 'requestStatusApprovedCls'
							} else if (PSAFS.EnumMetadata.protocol.ProtocolRequestCarModelState.constants.REJECTED.name === state) {
								meta.tdCls = 'requestStatusRejectedCls'
							} else {
								meta.tdCls = 'requestStatusNoneCls'
							}

							if (record.get(PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel.metadata.protocolRequestCarModelStateSwitchingPermissionLevel.name) === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
								meta.tdCls += ' bc-editable-cell';
							}

							return val.text;
						},
						align: 'center'
					}),
				];
			}
		}
	]
});