/**
 * Customer Contract State Model
 * - BL data is composite, "id" field is too deep
 *
 * @author petr.darbujan
 * @since 22.05.2018
 */
Ext.define('PSAFS.model.customer.contract.CustomerContractStateModel', {
    extend: 'PSAFS.modelGen.customer.contract.CustomerContractStateOTOModel',

	fields: [
		{
			name: 'id',
			type: 'string'
			// /**
			//  * @param {PSAFS.customer.contract.CustomerContractStateOTO / BC.KeyValueOTO} data
			//  * @return {string}
			//  */
			// calculate: function (data) {
			// 	return (data.contractState) ? data.contractState.id : data.id;
			// }
		},
		{
			name: 'text',
			type: 'string'
			// /**
			//  * @param {PSAFS.customer.contract.CustomerContractStateOTO / BC.KeyValueOTO} data
			//  * @return {string}
			//  */
			// calculate: function (data) {
			// 	return (data.contractState) ? data.contractState.text : data.text;
			// }
		}
	],

	idProperty: 'id'
});