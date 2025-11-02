Ext.define('Ext.locale.de_DE.data.validator.Length', {
	override: 'Ext.data.validator.Length',

	config: {
		minOnlyMessage: 'Die Länge muss mindestens {0} sein',
		maxOnlyMessage: 'Die Länge darf nicht mehr als {0} sein',
		bothMessage: 'Die Länge muss zwischen {0} und {1} liegen'
	}
});