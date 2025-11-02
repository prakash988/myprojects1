/**
 * Financial Approval Utils
 *
 * @author petr.darbujan
 * @since 08.11.2022
 */
Ext.define('PSAFS.utils.FinancialApprovalUtils', {

	requires: [
		'PSAFS.i18n'
	],

	uses: [
		'PSAFS.EnumMetadata'
	],

	singleton: true,

	/**
	 * item of @link{PSAFS.EnumMetadata.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestFilterType}
	 * @param {String} filterType
	 * @return {String}
	 */
	getRequestFilterTypeName: function (filterType) {
		switch (filterType) {
			case PSAFS.EnumMetadata.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestFilterType.constants.PENDING.name:
				return PSAFS.i18n.text.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestFilterType.constants.PENDING
			case PSAFS.EnumMetadata.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestFilterType.constants.OPEN.name:
				return PSAFS.i18n.text.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestFilterType.constants.OPEN
			case PSAFS.EnumMetadata.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestFilterType.constants.CLOSED.name:
				return PSAFS.i18n.text.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestFilterType.constants.CLOSED
		}
	}
});