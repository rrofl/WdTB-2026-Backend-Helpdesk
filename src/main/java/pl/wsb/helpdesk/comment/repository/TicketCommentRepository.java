package pl.wsb.helpdesk.comment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.helpdesk.comment.entity.TicketComment;

import java.util.List;

/**
 * Repozytorium komentarzy do zgłoszeń.
 * Nazwa {@code findByTicket_Title} przechodzi przez relację {@code TicketComment.ticket}
 * do kolumny {@code tickets.title}.
 */
public interface TicketCommentRepository extends JpaRepository<TicketComment, Long> {

    List<TicketComment> findByTicket_Title(String title);

    long countByInternalNote(Boolean internalNote);
}
