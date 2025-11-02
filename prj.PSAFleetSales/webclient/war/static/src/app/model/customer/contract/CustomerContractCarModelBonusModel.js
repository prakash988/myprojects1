/**
 * CustomerContractCarModelBonusModel
 * - It adds fields "id" and "text"
 * - It defines the idProperty value
 *
 * @author petr.darbujan
 * @since 11.06.2018
 */
Ext.define('PSAFS.model.customer.contract.CustomerContractCarModelBonusModel', {
	extend: 'PSAFS.modelGen.customer.contract.CustomerContractStateOTOModel',

	fields: [
		{
			name: 'id',
			type: 'string'
		},
		{
			name: 'text',
			type: 'string'
		}
	],

	idProperty: 'id'
});