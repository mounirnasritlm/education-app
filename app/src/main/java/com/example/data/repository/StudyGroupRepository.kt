package com.example.data.repository

import com.example.data.db.AppDatabase
import com.example.data.db.entities.GroupMessageEntity
import com.example.data.eddirasa.EddirasaDataset
import com.example.domain.models.GroupMessage
import com.example.domain.models.StudyGroup
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class StudyGroupRepository(
    private val database: AppDatabase
) {
    val groups: List<StudyGroup> = EddirasaDataset.defaultStudyGroups

    fun getGroupMessages(groupId: String): Flow<List<GroupMessageEntity>> {
        return database.groupMessageDao().getMessagesForGroup(groupId)
    }

    suspend fun postMessage(groupId: String, senderName: String, content: String, isTeacher: Boolean = false) {
        val entity = GroupMessageEntity(
            groupId = groupId,
            senderName = senderName,
            senderRole = if (isTeacher) "Professeur IA" else "Candidat BAC 3AS",
            content = content,
            timestamp = System.currentTimeMillis(),
            isTeacher = isTeacher
        )
        database.groupMessageDao().insertGroupMessage(entity)
    }

    suspend fun populateInitialMessagesIfEmpty(groupId: String) {
        val defaultPosts = listOf(
            GroupMessageEntity(
                groupId = groupId,
                senderName = "Professeur IA (Eddirasa)",
                senderRole = "Professeur IA",
                content = "Bienvenue dans le salon d'entraide BAC 3AS ! N'hésitez pas à poser vos questions sur le compte-rendu, la visée communicative ou les connecteurs logiques.",
                timestamp = System.currentTimeMillis() - 3600000 * 5,
                isTeacher = true
            ),
            GroupMessageEntity(
                groupId = groupId,
                senderName = "Amine DZ",
                senderRole = "Élève 3AS Sciences",
                content = "Salam ! Quelqu'un a une astuce infaillible pour ne pas confondre la visée testimoniale et informative dans le Projet 1 ?",
                timestamp = System.currentTimeMillis() - 3600000 * 3,
                isTeacher = false
            ),
            GroupMessageEntity(
                groupId = groupId,
                senderName = "Sara Tlemcen",
                senderRole = "Major de Promo 3AS",
                content = "La visée testimoniale s'appuie sur le témoignage direct (pronoms 'je/nous', souvenirs, vécus). Si l'historien s'efface pour donner des dates et statistiques brutes, c'est purement informatif !",
                timestamp = System.currentTimeMillis() - 3600000 * 2,
                isTeacher = false
            ),
            GroupMessageEntity(
                groupId = groupId,
                senderName = "Professeur IA (Eddirasa)",
                senderRole = "Professeur IA",
                content = "Exactement Sara ! Et n'oubliez pas : au BAC, citez toujours 2 indices du texte pour justifier votre réponse.",
                timestamp = System.currentTimeMillis() - 3600000,
                isTeacher = true
            )
        )
        for (post in defaultPosts) {
            database.groupMessageDao().insertGroupMessage(post)
        }
    }
}
