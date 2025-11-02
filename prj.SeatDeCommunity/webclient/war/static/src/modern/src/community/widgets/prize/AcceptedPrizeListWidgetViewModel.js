/**
 *AcceptedPrizeList Widget ViewModel
 *
 * @author priyanka.khatawate
 * @since 14-05-2019
 */
Ext.define('SDSC.community.widgets.prize.AcceptedPrizeListWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscAcceptedPrizeListWidgetViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ComponentConstants',
		'Ext.util.Format',
		'SDSC.i18n',
		'SDSC.modelGen.prize.AcceptedPrizeItemOTOModel',
		'SDSC.store.InfiniteStore'
	],


	data: {
		year: null,
		selectedRecord: null,
		acceptedPrizeListExportPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		profitTaxationReportGenerationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		totalTaxPaidBySeat: null
	},
	stores: {
		acceptedPrizeListStore: {
			type: 'InfiniteStore',
			url: 'prize/readAcceptedPrizeBrowseView.json',
			model: 'SDSC.modelGen.prize.AcceptedPrizeItemOTOModel',
			proxy: {
				extraParams: {
					year: '{year}'
				},
				reader: {
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
				}
			},
			listeners: {
				responsedata: 'onAcceptedPrizeListResponseData'
			}
		}
	},

	formulas: {
		widgetMenuButtonBehavior: {
			bind: {
				permission1: '{acceptedPrizeListExportPermissionLevel}',
				permission2: '{profitTaxationReportGenerationPermissionLevel}'
			},
			get: function (data) {
				return (data.permission1 === BC.EnumMetadata.permissionLevel.constants.ENABLED.name ||
					data.permission2 === BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},
		infoTextHtml: {
			bind: {
				permission: '{profitTaxationReportGenerationPermissionLevel}'
			},
			get: function (data) {

				var text = SDSC.i18n.text.competition.prize.acceptedPrizeListWidget.INFO_TEXT1;

				return (data.permission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name)
					? Ext.String.format(text, '<span style="text-decoration: underline;color:darkorange "> PDF herunterladen</span>')
					: Ext.String.format(text, 'PDF herunterladen')
			}
		},
		paidBySeatInfoTextHtml: {
			bind: {
				totalTaxPaidBySeat: '{totalTaxPaidBySeat}',
				maxTaxPaidBySeat: '{maxTaxPaidBySeat}'
			},
			get: function (data) {

				var text = SDSC.i18n.text.FUR_DAS_LAUFENDE_KALENDERJAHR_UBERNIMMT_SEAT_DEUTSCHLAND_DIE_PAUSCHALVERSTEUERUNG_IM_GESAMTWERT_VON__0__EUR_VON_MOGLICHEN__1____EUR__FUR_DICH_,
					totalTaxPaidBySeat = Ext.util.Format.number(data.totalTaxPaidBySeat || 0, BC.utils.ComponentConstants.numberFormat.decimal),
					maxTaxPaidBySeat = Ext.util.Format.number(data.maxTaxPaidBySeat || 0, BC.utils.ComponentConstants.numberFormat.integer);

				return Ext.String.format(text, totalTaxPaidBySeat, maxTaxPaidBySeat);
			}
		}
	}
});
