/**
 * Dialog Utils
 *
 * @author bretislav.kindl
 * @since 07.02.2022
 */
Ext.define('PSAFS.view.bonus.detail.BonusMessageUtils', {

	requires: [
		'BC.utils.MessageUtils'
	],

	singleton: true,

	/**
	 * @param {String[]} invalidatedProfitabilityStudyList
	 */
	showInvalidatedProfitabilityStudyDialog: function (invalidatedProfitabilityStudyList) {
		if(Ext.isEmpty(invalidatedProfitabilityStudyList)){
			return;
		}
		let msg = PSAFS.i18n.text.bonus.detail.BonusMessageUtils.invalidatedProfitabilityDialog.msg.HEADER;
		msg += "</br>";
		invalidatedProfitabilityStudyList.forEach((study) => {
			msg += study;
			msg += "</br>";
		});
		msg += PSAFS.i18n.text.bonus.detail.BonusMessageUtils.invalidatedProfitabilityDialog.msg.HEADER1;
		BC.utils.MessageUtils.showWarning(msg);
	}

});