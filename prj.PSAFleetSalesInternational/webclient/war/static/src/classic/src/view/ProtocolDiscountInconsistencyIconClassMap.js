/**
 * Protocol Discount Inconsistency IconClassMap
 *
 * @author petr.darbujan
 * @since 15.03.2021
 */
Ext.define('PSAFS.ProtocolDiscountInconsistencyIconClassMap', {

	requires: [
		'PSAFS.i18n'
	],

	singleton: true,

	Boolean: {
		iconClassType: 'font-awesome',
		items: {
			"true": {
				"iconClass": "fas fa-circle fa-red comboIcon red",
				"tooltip": PSAFS.i18n.text.protocolRequest.column.inconsistency.VALUE_TRUE
			},
			"false": {
				"iconClass": "fas fa-circle fa-green comboIcon green",
				"tooltip": PSAFS.i18n.text.protocolRequest.column.inconsistency.VALUE_FALSE
			}
		}
	}
});