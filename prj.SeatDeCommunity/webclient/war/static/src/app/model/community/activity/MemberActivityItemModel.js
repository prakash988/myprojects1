// Generated on 07.12.2016 10:23:42

Ext.define('SDSC.model.community.activity.MemberActivityItemModel', {
	extend: 'SDSC.modelGen.community.activity.MemberActivityItemOTOModel',

	requires: [
		'SDSC.model.community.member.MemberInfoModel',
		'SDSC.modelGen.community.activity.MemberActivityItemOTOModel'
	],

	hasOne: {
		name: SDSC.modelGen.community.activity.MemberActivityItemOTOModel.metadata.member.name,
		model: 'SDSC.model.community.member.MemberInfoModel'
	}
});