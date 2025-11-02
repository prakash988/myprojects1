/**
 * Protocol History Tab
 *
 * @author bretislav.kindl
 * @since 24.05.2021
 */
Ext.define('PSAFS.view.protocol.protocolHistory.ProtocolHistory', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsProtocolHistory',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.FilterLocalizedEnumCombo',
		'BC.utils.ClassicGridUtils',
		'BC.utils.DateUtils',
		'PSAFS.IconClassMap',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.component.grid.plugin.GridToolboxPlugin',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.ProtocolHistoryBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.ProtocolHistoryItemOTOModel',
		'PSAFS.view.protocol.protocolHistory.ProtocolHistoryController',
		'PSAFS.view.protocol.protocolHistory.ProtocolHistoryModel'
	],


	viewModel: {
		type: 'psafsProtocolHistoryModel'
	},

	controller: 'psafsProtocolHistoryController',

	bind: {
		title: '{tabTitle}'
	},

	layout: 'fit',

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfig}'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.protocol.ProtocolHistoryBrowseViewOTOModel.metadata.protocolHistoryListExportPermissionLevel.name
			},

			plugins: [
				{
					ptype: 'psafsGridToolboxPlugin',
					tools: [
						'-',
						BC.component.Button.createButtonDetail({
							handler: 'onBtnProtocolCRs',
							text: PSAFS.i18n.text.view.protocol.protocolHistory.ProtocolHistory.button.PROTOCOLCRS,
							highlight: true,
							hidden: true,
							bind: {
								permissionLevel: '{viewProtocolRequestListPermissionLevel}'
							}
						}),
						BC.component.Button.createButtonDetail({
							handler: 'onBtnProtocolFAWs',
							text: PSAFS.i18n.text.view.protocol.protocolHistory.ProtocolHistory.button.PROTOCOLFAWS,
							highlight: true,
							hidden: true,
							bind: {
								permissionLevel: '{viewFinancialApprovalListPermissionLevel}'
							}
						})
					]
				}
			],


			flex: 1,
			columns: function () {
				const metaData = PSAFS.modelGen.protocol.ProtocolHistoryItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.CHANGE_DATE,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.CHANGE_DATE,
						metadata: metaData.changedAt,
						cls: 'column--general-change-info',
						format: BC.utils.DateUtils.formats.DATE_TIME,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.CHANGE_USER,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.CHANGE_USER,
						metadata: metaData.changedByUserName,
						cls: 'column--general-change-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.CHANGE_TYPE,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.CHANGE_TYPE,
						metadata: metaData.changeType,
						cls: 'column--general-change-info',
						cellTooltip: true,
						filter: {
							xtype: 'bcFilterLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.protocol.ProtocolHistoryChangeType.systemName,
							addEmptyValue: true,
							listConfig: {
								minWidth: 120
							}
						},
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.PROTOCOL_OWNER,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.PROTOCOL_OWNER,
						metadata: metaData.protocolOwnerUserName,
						cls: 'column-header-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.PERIOD_FROM,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.PERIOD_FROM,
						metadata: metaData.protocolValidSince,
						cls: 'column-header-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.PERIOD_TILL,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.PERIOD_TILL,
						metadata: metaData.protocolValidUntil,
						cls: 'column-header-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.PROMO_CODES,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.PROMO_CODES,
						metadata: metaData.promoCodes,
						cls: 'column-header-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.PROTOCOL_STATE,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.PROTOCOL_STATE,
						metadata: metaData.protocolState,
						cls: 'column-header-info',
						cellTooltip: true,
						filter: {
							xtype: 'bcFilterLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.protocol.ProtocolState.systemName,
							addEmptyValue: true,
							listConfig: {
								minWidth: 120
							}
						},
					}),
					PSAFS.component.grid.ColumnFactory.confidentialColumn(metaData.confidential, 'column-header-info'),
					getCol({
						text: PSAFS.i18n.text.view.protocol.protocolHistory.ProtocolHistory.column.PROTOCOL_FINANCING_TYPE,
						tooltip: PSAFS.i18n.text.view.protocol.protocolHistory.ProtocolHistory.column.PROTOCOL_FINANCING_TYPE_TOOLTIP,
						metadata: metaData.protocolFinancingType,
						cls: 'column-header-info',
						cellTooltip: true,
						filter: {
							xtype: 'bcFilterLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.protocol.ProtocolFinancingType.systemName,
							addEmptyValue: true,
							listConfig: {
								minWidth: 120
							}
						}
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.SENT_TO_CUSTOMER,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.SENT_TO_CUSTOMER,
						metadata: metaData.sentToCustomer,
						cls: 'column-header-info',
						cellTooltip: true,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						}
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.SIGNED_BY_CUSTOMER,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.SIGNED_BY_CUSTOMER,
						metadata: metaData.signed,
						cls: 'column-header-info',
						cellTooltip: true,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						}
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.COMMENT,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.COMMENT,
						metadata: metaData.comment,
						cls: 'column-header-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.protocolHistory.ProtocolHistory.grid.label.PROTOCOLREQUESTTYPE,
						tooltip: PSAFS.i18n.text.view.protocol.protocolHistory.ProtocolHistory.grid.tooltip.PROTOCOLREQUESTTYPE,
						metadata: metaData.protocolRequestType,
						cls: 'column-discount-line-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.PROTOCOL_REQUEST_CODE,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.PROTOCOL_REQUEST_CODE,
						metadata: metaData.protocolRequestCode,
						cls: 'column-discount-line-info',
						cellTooltip: true,
						renderer: 'onRequestRenderer'
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.protocolHistory.ProtocolHistory.grid.label.PROTOCOLREQUESTSTATE,
						tooltip: PSAFS.i18n.text.view.protocol.protocolHistory.ProtocolHistory.grid.tooltip.PROTOCOLREQUESTSTATE,
						metadata: metaData.protocolRequestState,
						cls: 'column-discount-line-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.CAR_MODEL_CODE,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.CAR_MODEL_CODE,
						metadata: metaData.carModelCode,
						cls: 'column-discount-line-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.CAR_MODEL_NAME,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.CAR_MODEL_NAME,
						metadata: metaData.carModelName,
						cls: 'column-discount-line-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.TRANSFORM_TYPE,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.TRANSFORM_TYPE,
						metadata: metaData.transformType,
						cls: 'column-discount-line-info',
						cellTooltip: true,
						filter: {
							xtype: 'bcFilterLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.protocol.ProtocolRequestTransformType.systemName,
							addEmptyValue: true,
							listConfig: {
								minWidth: 120
							}
						},
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.CAR_COUNT,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.CAR_COUNT,
						metadata: metaData.carCount,
						cls: 'column-discount-line-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.DISCOUNT,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.DISCOUNT,
						metadata: metaData.discount,
						cls: 'column-discount-line-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.PROTOCOL_CAR_MODEL_VALID_SINCE,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.VALID_FROM,
						metadata: metaData.protocolCarModelValidSince,
						cls: 'column-discount-line-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.PROTOCOL_CAR_MODEL_VALID_UNTIL,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.PROTOCOL_CAR_MODEL_VALID_UNTIL,
						metadata: metaData.protocolCarModelValidUntil,
						cls: 'column-discount-line-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.protocolHistory.ProtocolHistory.grid.label.FINANCIALAPPROVALCODE,
						tooltip: PSAFS.i18n.text.view.protocol.protocolHistory.ProtocolHistory.grid.tooltip.FINANCIALAPPROVALCODE,
						metadata: metaData.financialApprovalCode,
						cellTooltip: true,
						renderer: 'onFawRenderer'
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.protocolHistory.ProtocolHistory.grid.label.FINANCIALAPPROVALSTATE,
						tooltip: PSAFS.i18n.text.view.protocol.protocolHistory.ProtocolHistory.grid.tooltip.FINANCIALAPPROVALSTATE,
						metadata: metaData.financialApprovalState,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.protocolHistory.ProtocolHistory.grid.label.FINANCIALAPPROVALCANCELLATIONREASON,
						tooltip: PSAFS.i18n.text.view.protocol.protocolHistory.ProtocolHistory.grid.tooltip.FINANCIALAPPROVALCANCELLATIONREASON,
						metadata: metaData.financialApprovalCancellationReason,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.DEALER_ACCESS_TYPE,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.DEALER_ACCESS_TYPE,
						metadata: metaData.dealerAccessType,
						cls: 'column-dealer-info',
						cellTooltip: true,
						filter: {
							xtype: 'bcFilterLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.protocol.ProtocolDealerAccessType.systemName,
							addEmptyValue: true,
							listConfig: {
								minWidth: 120
							}
						},
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.DEALER_NUMBER,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.DEALER_NUMBER,
						metadata: metaData.dealerNumber,
						cls: 'column-dealer-info',
						cellTooltip: true,
						renderer: 'onDealerRenderer'
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.DEALER_NAME,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.DEALER_NAME,
						metadata: metaData.dealerName,
						cls: 'column-dealer-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.PROTOCOL_DEALER_VALID_SINCE,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.PROTOCOL_DEALER_VALID_SINCE,
						metadata: metaData.protocolDealerValidSince,
						cls: 'column-dealer-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.PROTOCOL_DEALER_VALID_UNTIL,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.PROTOCOL_DEALER_VALID_UNTIL,
						metadata: metaData.protocolDealerValidUntil,
						cls: 'column-dealer-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.CUSTOMER_NATIONAL_IDENT,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.CUSTOMER_NATIONAL_IDENT,
						metadata: metaData.customerNationalIdent,
						cls: 'column-leaser-info',
						cellTooltip: true,
						renderer: 'onNationalRenderer'
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.CUSTOMER_LEGAL_NAME,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.CUSTOMER_LEGAL_NAME,
						metadata: metaData.customerLegalName,
						cls: 'column-leaser-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.PROTOCOL_LEASER_VALID_SINCE,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.PROTOCOL_LEASER_VALID_SINCE,
						metadata: metaData.protocolLeaserValidSince,
						cls: 'column-leaser-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.PROTOCOL_LEASER_VALID_UNTIL,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.PROTOCOL_LEASER_VALID_UNTIL,
						metadata: metaData.protocolLeaserValidUntil,
						cls: 'column-leaser-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.BENEFITNAME,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.BENEFITNAME,
						metadata: metaData.benefitName,
						cls: 'column-benefit-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.BENEFITDESCRIPTION,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.BENEFITDESCRIPTION,
						metadata: metaData.benefitDescription,
						cls: 'column-benefit-info',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.protocol.protocolHistory.grid.label.DELETED,
						tooltip: PSAFS.i18n.text.protocol.protocolHistory.grid.tooltip.DELETED,
						metadata: metaData.deleted,
						cls: 'column-deleted',
						cellTooltip: true,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						}
					})
				]
			}  //columns end
		}  // browseGrid end
	]
});