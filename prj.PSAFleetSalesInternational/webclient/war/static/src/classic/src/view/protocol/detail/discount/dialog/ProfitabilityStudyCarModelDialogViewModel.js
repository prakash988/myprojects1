/**
 * Profitability Study Car Model Dialog View Model
 *
 * @author bretislav.kindl
 * @since 13.01.2022
 */
Ext.define('PSAFS.view.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProfitabilityStudyCarModelDialogViewModel',

	requires: [
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel'
	],

	formulas: {
		dialogTitle: {
			bind: '{dialogData}',
			get: function (dialogData) {
				const text = PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.TITLE;
				if(!Ext.isEmpty(dialogData) && dialogData.hasOwnProperty(PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.carModelCode.name) && dialogData.hasOwnProperty(PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.carModelName.name)){
					return text + ' - ' + dialogData[PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.carModelCode.name] + '	' + dialogData[PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.carModelName.name];
				}
				return text;
			}
		}
	},

	data: {
		dialogData: null,
		protocolCarModelId: null,
		jsonController: null
	}
});